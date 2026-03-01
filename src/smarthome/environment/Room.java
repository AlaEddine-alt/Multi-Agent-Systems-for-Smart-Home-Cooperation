package smarthome.environment;

import java.util.ArrayList;
import java.util.List;

public class Room {

    private final String name;
    private final List<SmartObject> objects = new ArrayList<>();

    public Room(String name) {
        this.name = name;
    }

    public void addObject(SmartObject obj) {
        objects.add(obj);
    }

    public String getName() {
        return name;
    }

    public List<SmartObject> getObjects() {
        return objects;
    }
}
