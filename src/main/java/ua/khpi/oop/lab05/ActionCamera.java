package ua.khpi.oop.lab05;

public final class ActionCamera extends Camera {
    private int framesPerSecond;

    public ActionCamera(String brand, double price, int battery, double res, int fps) {
        super(brand, price, battery, res);
        this.framesPerSecond = fps;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println(", Max FPS: " + framesPerSecond);
    }
}