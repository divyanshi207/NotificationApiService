package notification.api.notificationApiService.pubsub.primary;

public interface GenericProvider {
    boolean sendNotification(String topic,String message);
}

