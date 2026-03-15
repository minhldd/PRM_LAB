package com.example.lab9;

public class CongViec {
    private final int id;
    private final String tenCongViec;
    private final String noiDung;

    public CongViec(int id, String tenCongViec, String noiDung) {
        this.id = id;
        this.tenCongViec = tenCongViec;
        this.noiDung = noiDung;
    }

    public int getId() {
        return id;
    }

    public String getTenCongViec() {
        return tenCongViec;
    }

    public String getNoiDung() {
        return noiDung;
    }
}
