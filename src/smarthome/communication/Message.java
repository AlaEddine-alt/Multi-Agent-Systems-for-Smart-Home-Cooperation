package smarthome.communication;

public class Message {

    private final String sender;
    private final String receiver;
    private final String type;
    private final Object content;

    public Message(String sender, String receiver, String type, Object content) {

        this.sender = sender;
        this.receiver = receiver;
        this.type = type;
        this.content = content;
    }

    public String getSender() { return sender; }
    public String getReceiver() { return receiver; }
    public String getType() { return type; }
    public Object getContent() { return content; }

}