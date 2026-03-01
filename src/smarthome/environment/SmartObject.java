package smarthome.environment;

public class SmartObject {

    private final String name;
    private boolean available;

    public SmartObject(String name) {
        this.name = name;
        this.available = true;
    }

    public String getName() {
        return name;
    }

    public boolean isAvailable() {
        return available;
    }

    public void use() {
        available = false;
    }
}