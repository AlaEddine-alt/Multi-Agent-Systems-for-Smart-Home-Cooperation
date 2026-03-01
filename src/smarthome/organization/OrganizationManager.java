package smarthome.organization;

import smarthome.agent.core.Agent;

import java.util.ArrayList;
import java.util.List;

public class OrganizationManager {

    private final List<Agent> agents = new ArrayList<>();

    public void registerAgent(Agent agent) {

        agents.add(agent);

        System.out.println("[ORGANIZATION] Agent registered: "
                + agent.getName()
                + " | Role: "
                + agent.getRole());
    }
}
