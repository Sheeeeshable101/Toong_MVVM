package com.example.mvvm;

public class BreadItem {
    private int id;
    private String name;
    private String price;
    private int imageRes;
    private String description;

    public BreadItem(int id, String name, String price, int imageRes, String description) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.imageRes = imageRes;
        this.description = description;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getPrice() { return price; }
    public int getImageRes() { return imageRes; }
    public String getDescription() { return description; }
}
