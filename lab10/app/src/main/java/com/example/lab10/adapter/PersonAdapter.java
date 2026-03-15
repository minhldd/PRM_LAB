package com.example.lab10.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lab10.R;
import com.example.lab10.data.Person;

import java.util.ArrayList;
import java.util.List;

public class PersonAdapter extends RecyclerView.Adapter<PersonAdapter.MyViewHolder> {

    public interface PersonActionListener {
        void onEdit(Person person);
        void onDelete(Person person);
    }

    private final Context context;
    private final PersonActionListener listener;
    private List<Person> personList = new ArrayList<>();

    public PersonAdapter(Context context, PersonActionListener listener) {
        this.context = context;
        this.listener = listener;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.person_item, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        Person person = personList.get(position);
        holder.firstName.setText(person.getFirstName());
        holder.lastName.setText(person.getLastName());

        holder.editImage.setOnClickListener(v -> listener.onEdit(person));
        holder.itemView.setOnLongClickListener(v -> {
            listener.onDelete(person);
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return personList.size();
    }

    public void setPeople(List<Person> people) {
        personList = people;
        notifyDataSetChanged();
    }

    static class MyViewHolder extends RecyclerView.ViewHolder {
        final TextView firstName;
        final TextView lastName;
        final ImageView editImage;

        MyViewHolder(@NonNull View itemView) {
            super(itemView);
            firstName = itemView.findViewById(R.id.tvFirstName);
            lastName = itemView.findViewById(R.id.tvLastName);
            editImage = itemView.findViewById(R.id.ivEdit);
        }
    }
}
