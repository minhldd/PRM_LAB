package com.example.lab4;

public class Drink {
    private int image;
    private String name;
    private String desc;
    private int price;

    public Drink(int image, String name, String desc, int price) {
        this.image = image;
        this.name = name;
        this.desc = desc;
        this.price = price;
    }

    public int getImage() { return image; }
    public String getName() { return name; }
    public String getDesc() { return desc; }
    public int getPrice() { return price; }
}

