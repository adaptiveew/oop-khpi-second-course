package ua.khpi.oop.lab03;

/**
 * Клас, що представляє майстра (техніка) сервісного центру.
 * @author Кочетков Максим
 */
public class Technician {
    private String techId;
    private String name;

    /**
     * Конструктор для створення об'єкта майстра.
     * @param techId табельний номер майстра
     * @param name ім'я майстра
     */
    public Technician(String techId, String name) {
        this.techId = techId;
        this.name = name;
    }

    @Override
    public String toString() {
        return name + " (ID: " + techId + ")";
    }
}
