package smarthome.agent.bdi;

import smarthome.agent.core.Agent;
import smarthome.communication.Message;
import smarthome.communication.MessageBus;
import smarthome.environment.Environment;
import smarthome.organization.role.Role;
import smarthome.task.Task;

import java.util.ArrayList;
import java.util.List;

public class BDIAgent extends Agent {

    private final List<Belief> beliefs = new ArrayList<>();
    private final List<Desire> desires = new ArrayList<>();
    private final List<Intention> intentions = new ArrayList<>();

    private Task currentTask;

    public BDIAgent(String name, Environment env) {
        super(name, env, Role.BDI_AGENT);
    }

    @Override
    public void perceive() {

        beliefs.clear();

        System.out.println("[" + name + "][PERCEIVE] Analyse de l'environnement...");

        beliefs.add(new Belief(
                "Nombre de tâches disponibles : "
                        + environment.getAvailableTasks().size()));
    }

    @Override
    public void processMessages() {

        Message msg;

        while((msg = MessageBus.receive(name)) != null) {

            System.out.println("[" + name + "][RECEIVE] " + msg.getContent());

            beliefs.add(new Belief("Message reçu : " + msg.getContent()));
        }
    }

    @Override
    public void decide() {

        desires.clear();
        intentions.clear();

        System.out.println("[" + name + "][DELIBERATE] Génération des désirs...");

        desires.add(new Desire("Compléter les tâches disponibles"));

        for(Task task : environment.getAvailableTasks()) {

            if(task.assignTo(this)) {

                Intention intention =
                        new Intention("Exécuter : " + task.getDescription());

                intentions.add(intention);

                currentTask = task;

                System.out.println("[" + name + "][INTENTION] "
                        + intention.getDescription());

                break;
            }
        }
    }

    @Override
    public void act() {

        if(currentTask != null) {

            System.out.println("[" + name + "][ACT] Exécution de la tâche : "
                    + currentTask.getDescription());

            currentTask.start();
            currentTask.complete();

            sendMessage("AgentNettoyeur",
                    "Confirmation : " + currentTask.getDescription());

            currentTask = null;
        }
    }
}
