package com.contest;

import java.util.Locale;

public class Computer {
    private int id;
    private String manufacturer;
    private int year;
    private double price;
    public Computer() {
        id=1;
        manufacturer="Unknown";
        year = 2026;
    }
    public Computer(int id, String manufacturer, int year, double price) {
        if(id > 0) this.id = id;
        else throw IllegalArgumentException("ID phai lon hon 0");
        if(manufacturer != null || !manufacturer.isEmpty()) this.manufacturer = manufacturer;
        else throw IllegalArgumentException("Nha san xuat khong duoc de trong");
        if(year > 1900) this.year = year;
        else throw IllegalArgumentException("Nam san xuat phai lon hon 1900");
        if(price > 0.0) this.price = price;
        else throw IllegalArgumentException("Gia phai lon hon 0.0");
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        if(id > 0) this.id = id;
        else System.out.println("ID phai lon hon 0");
    }
    public String getManufacturer() {
        return manufacturer;
    }
    public void setManufacturer(String manufacturer) {
        if(manufacturer != null || !manufacturer.isEmpty()) this.manufacturer = manufacturer;
        else System.out.println("Nha san xuat khong duoc de trong");
    }
    public int getYear() {
        return year;
    }
    public void setYear(int year) {
        if(year > 1900) this.year = year;
        else System.out.println("Nam san xuat phai lon hon 1900");
    }
    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        if(price > 0.0) this.price = price;
        else System.out.println("Gia phai lon hon 0.0");
    }
    public void displayInfo(){
        System.out.println("ID: "+id);
        System.out.println("Nha san xuat: "+manufacturer);
        System.out.println("Nam san xuat: "+year);
        System.out.printf(Locale.US,"Gia: %.2f%n", price);
    }
}
