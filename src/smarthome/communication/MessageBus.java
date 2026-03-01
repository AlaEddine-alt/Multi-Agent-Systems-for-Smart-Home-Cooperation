package smarthome.communication;

import java.util.*;


public class MessageBus {

    private static final Map<String, Queue<Message>> mailboxes = new HashMap<>();

    public static synchronized void register(String agentName) {
        mailboxes.put(agentName, new LinkedList<>());
    }

    public static synchronized void send(Message message) {

        Queue<Message> mailbox = mailboxes.get(message.getReceiver());

        if(mailbox != null) {
            mailbox.add(message);
            System.out.println("[MESSAGE BUS] " +
                    message.getSender() +
                    " -> " +
                    message.getReceiver() +
                    " | " +
                    message.getContent());
        }
    }

    public static synchronized Message receive(String agentName) {

        Queue<Message> mailbox = mailboxes.get(agentName);

        if(mailbox == null) return null;

        return mailbox.poll();
    }
}
