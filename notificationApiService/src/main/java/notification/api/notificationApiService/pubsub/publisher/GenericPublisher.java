package notification.api.notificationApiService.pubsub.publisher;

public interface GenericPublisher {
    public void sendDataToIngest(Object data);

    void sendDataToAudit(Object data);

    public void sendNotification(String topic, String message);
}
