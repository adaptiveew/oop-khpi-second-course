package ua.khpi.oop.lab05;

public class Device {
    private String brand;
    private double rentalPrice;

    public Device(String brand, double rentalPrice) {
        this.brand = brand;
        this.rentalPrice = rentalPrice;
    }

    public void displayInfo() {
        System.out.print("Brand: " + brand + ", Price: " + rentalPrice + " UAH");
    }
}