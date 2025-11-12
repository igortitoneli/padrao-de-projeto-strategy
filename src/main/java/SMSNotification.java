public class SMSNotification implements Notification {
    private String destination;
    private String content;

    public SMSNotification(
        String destination,
        String content
    ) {
        this.destination = destination;
        this.content = content;
    }

    public String send() {
        return "enviando sms para " + this.destination + " com conteudo " + this.content;
    }
}
