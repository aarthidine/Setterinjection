package org.example;
public class Laptop {
    private String brand;
    private int price;
    private Battery battery;

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public Battery getBattery() {
        return battery;
    }

    public void setBattery(Battery battery) {
        this.battery = battery;
    }

    public void start() {
        battery.charge();
        System.out.println(brand + " laptop started, price: " + price);
    }
}
