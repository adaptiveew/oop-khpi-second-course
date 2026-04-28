package ua.khpi.oop.lab05;

public class PortableDevice extends Device {
    private int batteryCapacity;

    public PortableDevice(String brand, double price, int battery) {
        super(brand, price);
        this.batteryCapacity = battery;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.print(", Battery: " + batteryCapacity + " mAh");
    }
}