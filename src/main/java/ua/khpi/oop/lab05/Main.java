package ua.khpi.oop.lab05;

// Бібліотека для аналізу пам'яті
import org.openjdk.jol.info.ClassLayout;

public class Main {
    public static void main(String[] args) {
        // Створюємо об'єкт ієрархії за варіантом
        // Аргументи: бренд, ціна, батарея, мегапікселі, FPS
        ActionCamera actionCam = new ActionCamera("GoPro Hero 12", 600.0, 1720, 27.0, 120);

        System.out.println("=== Результати Лабораторної роботи №5 ===");
        System.out.println();

        // Демонстрація роботи методів
        System.out.println("1. Дані про пристрій (через displayInfo):");
        actionCam.displayInfo();

        System.out.println("\n" + "-".repeat(40));

        // Аналіз пам'яті за допомогою JOL
        System.out.println("2. Структура об'єкта в оперативній пам'яті:");
        System.out.println(ClassLayout.parseInstance(actionCam).toPrintable());

        System.out.println("=".repeat(40));
    }
}