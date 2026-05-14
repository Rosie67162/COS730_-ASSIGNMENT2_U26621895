public class NotificationService {

    // ONLY sends notifications
    public void sendResult(
            Researcher researcher,
            String result) {

        researcher.receiveNotification(result);
    }
}