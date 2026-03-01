package smarthome.environment;

import smarthome.task.Task;

import java.util.*;

public class Environment {

    private final List<Task> tasks = new ArrayList<>();
    private final List<Room> rooms = new ArrayList<>();

    public synchronized void addRoom(Room room) {
        rooms.add(room);
    }

    public synchronized void addTask(Task task) {
        tasks.add(task);
    }

    public synchronized List<Task> getAvailableTasks() {

        List<Task> available = new ArrayList<>();

        for(Task t : tasks) {
            if(t.isAvailable() && t.dependenciesSatisfied())
                available.add(t);
        }

        return available;
    }

    public void printRooms() {
        for(Room r : rooms) {
            System.out.println("Room: " + r.getName());
        }
    }

    public synchronized void printAllTasks() {
        for(Task t : tasks) {
            System.out.println("Task: " + t.getDescription()
                    + " | Room: " + t.getRoomName()
                    + " | Status: " + t.getStatus());
        }
    }
}
