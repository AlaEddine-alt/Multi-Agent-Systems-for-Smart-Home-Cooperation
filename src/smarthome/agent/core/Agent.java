package smarthome.agent.core;

import smarthome.communication.Message;
import smarthome.communication.MessageBus;
import smarthome.environment.Environment;
import smarthome.organization.role.Role;

public abstract class Agent {

    protected final String name;
    protected final Environment environment;
    protected final Role role;

    public Agent(String name, Environment env, Role role) {

        this.name = name;
        this.environment = env;
        this.role = role;

        MessageBus.register(name);
    }

    public abstract void perceive();
    public abstract void decide();
    public abstract void act();
    public abstract void processMessages();

    public void sendMessage(String receiver, String content) {
        MessageBus.send(new Message(name, receiver, "INFO", content));
    }

    public void step() {

        perceive();
        processMessages();
        decide();
        act();
    }

    public String getName() { return name; }
    public Role getRole() { return role; }
}