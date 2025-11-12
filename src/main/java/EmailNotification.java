public class EmailNotification implements Notification {
    private String destination;
    private String content;

    public EmailNotification(
            String destination,
            String content
    ) {
        this.destination = destination;
        this.content = content;
    }

    public String send() {
        return "enviando email para " + this.destination + " com conteudo " + this.content;
    }
}
