package smarthome.task;

import smarthome.agent.core.Agent;

public class Task {

    private final String id;
    private final String description;
    private final String roomName;

    private Task dependency;

    private TaskStatus status;
    private Agent assignedAgent;

    public Task(String id, String description, String roomName) {

        this.id = id;
        this.description = description;
        this.roomName = roomName;
        this.status = TaskStatus.PENDING;
    }

    public void setDependency(Task dependency) {
        this.dependency = dependency;
    }

    public boolean dependenciesSatisfied() {

        if(dependency == null) return true;

        return dependency.getStatus() == TaskStatus.COMPLETED;
    }

    public synchronized boolean assignTo(Agent agent) {

        if(status == TaskStatus.PENDING && dependenciesSatisfied()) {

            assignedAgent = agent;
            status = TaskStatus.ASSIGNED;

            System.out.println("[TASK] " + description
                    + " assigned to " + agent.getName()
                    + " in room " + roomName);

            return true;
        }

        return false;
    }

    public synchronized void start() {

        status = TaskStatus.IN_PROGRESS;

        System.out.println("[TASK] " + description
                + " started in room " + roomName);
    }

    public synchronized void complete() {

        status = TaskStatus.COMPLETED;

        System.out.println("[TASK] " + description
                + " completed in room " + roomName);
    }

    public boolean isAvailable() {
        return status == TaskStatus.PENDING;
    }

    public String getDescription() {
        return description;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public String getRoomName() {
        return roomName;
    }
}
