public class PushNotification implements Notification {
    private String destination;
    private String content;

    public PushNotification(
            String destination,
            String content
    ) {
        this.destination = destination;
        this.content = content;
    }

    public String send() {
        return "enviando push para " + this.destination + " com conteudo " + this.content;
    }
}
