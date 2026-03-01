import smarthome.agent.bdi.BDIAgent;
import smarthome.agent.reactive.ReactiveAgent;
import smarthome.environment.Environment;
import smarthome.environment.Room;
import smarthome.environment.SmartObject;
import smarthome.organization.OrganizationManager;
import smarthome.task.Task;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {

        System.out.println("==========================================");
        System.out.println("   SIMULATION MAS - MAISON INTELLIGENTE  ");
        System.out.println("==========================================\n");

        Environment env = new Environment();

        /* -----------------------------
           1️⃣ INITIALISATION DES PIÈCES
        ------------------------------ */

        Room cuisine = new Room("Cuisine");
        Room salon = new Room("Salon");

        cuisine.addObject(new SmartObject("Vaisselle"));
        cuisine.addObject(new SmartObject("Poubelle"));
        salon.addObject(new SmartObject("Sac poubelle"));

        env.addRoom(cuisine);
        env.addRoom(salon);

        System.out.println("[ENVIRONNEMENT] Pièces initialisées :");
        env.printRooms();
        System.out.println();

        /* -----------------------------
           2️⃣ CRÉATION DES TÂCHES
        ------------------------------ */

        Task nettoyerCuisine = new Task("1", "Nettoyer la cuisine", "Cuisine");
        Task laverVaisselle = new Task("2", "Laver la vaisselle", "Cuisine");
        Task collecterDechets = new Task("3", "Collecter les déchets", "Cuisine");
        Task sortirPoubelle = new Task("4", "Sortir la poubelle", "Salon");

        // Dépendance : collecter avant de sortir
        sortirPoubelle.setDependency(collecterDechets);

        env.addTask(nettoyerCuisine);
        env.addTask(laverVaisselle);
        env.addTask(collecterDechets);
        env.addTask(sortirPoubelle);

        System.out.println("[ENVIRONNEMENT] Tâches initiales créées :");
        env.printAllTasks();
        System.out.println();

        /* -----------------------------
           3️⃣ ORGANISATION & AGENTS
        ------------------------------ */

        OrganizationManager org = new OrganizationManager();

        ReactiveAgent agentReactif = new ReactiveAgent("AgentNettoyeur", env);
        BDIAgent agentBDI = new BDIAgent("AgentPlanificateur", env);

        org.registerAgent(agentReactif);
        org.registerAgent(agentBDI);

        System.out.println();

        /* -----------------------------
           4️⃣ BOUCLE DE SIMULATION
        ------------------------------ */

        for(int step = 1; step <= 4; step++) {

            System.out.println("------------ ÉTAPE DE SIMULATION " + step + " ------------");

            if(step == 3) {
                Task organiserSalon =
                        new Task("5", "Organiser le salon", "Salon");

                env.addTask(organiserSalon);

                System.out.println("[ENVIRONNEMENT] Nouvelle tâche dynamique ajoutée : Organiser le salon (Salon)");
            }

            agentReactif.step();
            agentBDI.step();

            System.out.println();
        }

        /* -----------------------------
           5️⃣ ÉTAT FINAL
        ------------------------------ */

        System.out.println("=========== ÉTAT FINAL DE L'ENVIRONNEMENT ===========");
        env.printAllTasks();

        System.out.println("\n==========================================");
        System.out.println("   SIMULATION TERMINÉE AVEC SUCCÈS       ");
        System.out.println("==========================================");
    }
}