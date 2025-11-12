public class NotificationService {
    private NotificationService() {}
    public static NotificationService instance = new NotificationService();
    public static NotificationService getInstance() {
        return NotificationService.instance;
    }
    public String sendNotification(Notification notification) {
        return notification.send();
    }
}
