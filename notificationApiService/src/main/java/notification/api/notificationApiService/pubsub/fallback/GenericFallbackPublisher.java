package notification.api.notificationApiService.pubsub.fallback;

public interface GenericFallbackPublisher {
    boolean sendNotification(String topic,String message);
}

