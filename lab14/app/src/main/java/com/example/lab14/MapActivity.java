package com.example.lab14;

import android.Manifest;
import android.content.pm.PackageManager;
import android.location.Address;
import android.location.Geocoder;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.Toast;

import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.appcompat.app.AppCompatActivity;

import org.osmdroid.config.Configuration;
import org.osmdroid.tileprovider.tilesource.TileSourceFactory;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.views.MapView;
import org.osmdroid.views.overlay.Marker;
import org.osmdroid.views.overlay.mylocation.GpsMyLocationProvider;
import org.osmdroid.views.overlay.mylocation.MyLocationNewOverlay;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MapActivity extends AppCompatActivity {
    private static final int LOCATION_REQUEST_CODE = 1001;

    private MapView mapView;
    private MyLocationNewOverlay myLocationOverlay;
    private Marker searchMarker;
    private ArrayAdapter<String> suggestionAdapter;
    private String latestSuggestionQuery = "";
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // osmdroid requires an explicit user agent for tile requests.
        Configuration.getInstance().load(getApplicationContext(),
                getSharedPreferences("osmdroid", MODE_PRIVATE));
        Configuration.getInstance().setUserAgentValue(getPackageName());

        setContentView(R.layout.activity_map);
        setTitle(R.string.map_title);

        mapView = findViewById(R.id.mapView);
        AutoCompleteTextView edtSearchPlace = findViewById(R.id.edtSearchPlace);
        Button btnSearchPlace = findViewById(R.id.btnSearchPlace);

        edtSearchPlace.setThreshold(2);
        suggestionAdapter = new ArrayAdapter<>(this, android.R.layout.simple_dropdown_item_1line, new ArrayList<>());
        edtSearchPlace.setAdapter(suggestionAdapter);

        mapView.setTileSource(TileSourceFactory.MAPNIK);
        mapView.setMultiTouchControls(true);

        GeoPoint hoChiMinhCity = new GeoPoint(10.7769, 106.7009);
        mapView.getController().setZoom(15.0);
        mapView.getController().setCenter(hoChiMinhCity);

        searchMarker = new Marker(mapView);
        searchMarker.setPosition(hoChiMinhCity);
        searchMarker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM);
        searchMarker.setTitle(getString(R.string.marker_title));
        searchMarker.setSnippet(getString(R.string.marker_snippet));
        mapView.getOverlays().add(searchMarker);

        setupMyLocationOverlay();

        btnSearchPlace.setOnClickListener(v ->
                searchPlace(edtSearchPlace.getText().toString().trim()));

        edtSearchPlace.setOnItemClickListener((parent, view, position, id) ->
                searchPlace(parent.getItemAtPosition(position).toString()));

        edtSearchPlace.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String query = s.toString().trim();
                latestSuggestionQuery = query;
                if (query.length() < 2) {
                    suggestionAdapter.clear();
                    return;
                }
                loadSuggestions(query);
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        findViewById(R.id.btnCurrentLocation).setOnClickListener(v -> moveToCurrentLocation());

        requestLocationPermissionIfNeeded();
    }

    private void setupMyLocationOverlay() {
        myLocationOverlay = new MyLocationNewOverlay(new GpsMyLocationProvider(this), mapView);
        myLocationOverlay.enableFollowLocation();
        mapView.getOverlays().add(myLocationOverlay);
    }

    private void searchPlace(String query) {
        if (query.isEmpty()) {
            Toast.makeText(this, R.string.place_not_found, Toast.LENGTH_SHORT).show();
            return;
        }

        executor.execute(() -> {
            Geocoder geocoder = new Geocoder(this, Locale.getDefault());
            try {
                List<Address> addresses = geocoder.getFromLocationName(query, 1);
                if (addresses == null || addresses.isEmpty()) {
                    runOnUiThread(() -> Toast.makeText(this, R.string.place_not_found, Toast.LENGTH_SHORT).show());
                    return;
                }

                Address address = addresses.get(0);
                GeoPoint geoPoint = new GeoPoint(address.getLatitude(), address.getLongitude());
                runOnUiThread(() -> {
                    searchMarker.setPosition(geoPoint);
                    searchMarker.setTitle(query);
                    searchMarker.setSnippet(address.getAddressLine(0));
                    mapView.getController().animateTo(geoPoint);
                    mapView.getController().setZoom(16.0);
                    mapView.invalidate();
                });
            } catch (IOException e) {
                runOnUiThread(() -> Toast.makeText(this, R.string.place_not_found, Toast.LENGTH_SHORT).show());
            }
        });
    }

    private void loadSuggestions(String query) {
        executor.execute(() -> {
            Geocoder geocoder = new Geocoder(this, Locale.getDefault());
            try {
                List<Address> addresses = geocoder.getFromLocationName(query, 5);
                ArrayList<String> suggestions = new ArrayList<>();
                if (addresses != null) {
                    for (Address address : addresses) {
                        String line = address.getAddressLine(0);
                        if (line != null && !suggestions.contains(line)) {
                            suggestions.add(line);
                        }
                    }
                }

                runOnUiThread(() -> {
                    if (!query.equals(latestSuggestionQuery)) {
                        return;
                    }
                    suggestionAdapter.clear();
                    suggestionAdapter.addAll(suggestions);
                    suggestionAdapter.notifyDataSetChanged();
                });
            } catch (IOException ignored) {
            }
        });
    }

    private void moveToCurrentLocation() {
        if (!hasLocationPermission()) {
            requestLocationPermissionIfNeeded();
            return;
        }

        GeoPoint currentLocation = myLocationOverlay.getMyLocation();
        if (currentLocation != null) {
            mapView.getController().animateTo(currentLocation);
            mapView.getController().setZoom(17.0);
        } else {
            myLocationOverlay.runOnFirstFix(() ->
                    runOnUiThread(() -> {
                        GeoPoint firstFix = myLocationOverlay.getMyLocation();
                        if (firstFix != null) {
                            mapView.getController().animateTo(firstFix);
                            mapView.getController().setZoom(17.0);
                        } else {
                            Toast.makeText(this, R.string.location_unavailable, Toast.LENGTH_SHORT).show();
                        }
                    }));
        }
    }

    private boolean hasLocationPermission() {
        return ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                == PackageManager.PERMISSION_GRANTED
                || ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION)
                == PackageManager.PERMISSION_GRANTED;
    }

    private void requestLocationPermissionIfNeeded() {
        if (!hasLocationPermission()) {
            ActivityCompat.requestPermissions(
                    this,
                    new String[]{
                            Manifest.permission.ACCESS_FINE_LOCATION,
                            Manifest.permission.ACCESS_COARSE_LOCATION
                    },
                    LOCATION_REQUEST_CODE
            );
        } else {
            myLocationOverlay.enableMyLocation();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        mapView.onResume();
        if (hasLocationPermission()) {
            myLocationOverlay.enableMyLocation();
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        myLocationOverlay.disableMyLocation();
        mapView.onPause();
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == LOCATION_REQUEST_CODE) {
            if (hasLocationPermission()) {
                myLocationOverlay.enableMyLocation();
            } else {
                Toast.makeText(this, R.string.location_permission_denied, Toast.LENGTH_SHORT).show();
            }
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executor.shutdown();
    }
}
