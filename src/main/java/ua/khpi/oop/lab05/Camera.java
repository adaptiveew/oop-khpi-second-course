package ua.khpi.oop.lab05;

public class Camera extends PortableDevice {
    private double resolution;

    public Camera(String brand, double price, int battery, double res) {
        super(brand, price, battery);
        this.resolution = res;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.print(", Res: " + resolution + " MP");
    }
}