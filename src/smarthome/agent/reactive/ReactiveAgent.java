package smarthome.agent.reactive;

import smarthome.agent.core.Agent;
import smarthome.communication.Message;
import smarthome.communication.MessageBus;
import smarthome.environment.Environment;
import smarthome.organization.role.Role;
import smarthome.task.Task;

public class ReactiveAgent extends Agent {

    private Task currentTask;

    public ReactiveAgent(String name, Environment env) {
        super(name, env, Role.CLEANER);
    }

    public void perceive() {
        System.out.println("[" + name + "][PERCEIVE] Checking environment...");
    }

    public void processMessages() {

        Message msg;

        while((msg = MessageBus.receive(name)) != null) {
            System.out.println("[" + name + "][RECEIVE] " + msg.getContent());
        }
    }

    public void decide() {

        for(Task task : environment.getAvailableTasks()) {

            System.out.println("[" + name + "][DECIDE] Found task: "
                    + task.getDescription());

            if(task.assignTo(this)) {
                currentTask = task;
                break;
            }
        }
    }

    public void act() {

        if(currentTask != null) {

            System.out.println("[" + name + "][ACT] Executing task: "
                    + currentTask.getDescription());

            currentTask.start();
            currentTask.complete();

            // Notify planner
            sendMessage("Planner1",
                    "Task completed: " + currentTask.getDescription());

            currentTask = null;
        }
    }
}