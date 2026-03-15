package com.example.lab3;

public class Fruit {
    private int imageResId; // Dành cho ảnh trong drawable
    private String imageUri; // Dành cho ảnh từ bộ nhớ máy
    private String title;
    private String desc;

    // Constructor cho ảnh drawable
    public Fruit(int imageResId, String title, String desc) {
        this.imageResId = imageResId;
        this.imageUri = null;
        this.title = title;
        this.desc = desc;
    }

    // Constructor cho ảnh từ Uri
    public Fruit(String imageUri, String title, String desc) {
        this.imageResId = 0;
        this.imageUri = imageUri;
        this.title = title;
        this.desc = desc;
    }

    public int getImage() { return imageResId; }
    public void setImage(int image) { this.imageResId = image; this.imageUri = null; }

    public String getImageUri() { return imageUri; }
    public void setImageUri(String uri) { this.imageUri = uri; this.imageResId = 0; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDesc() { return desc; }
    public void setDesc(String desc) { this.desc = desc; }
}
