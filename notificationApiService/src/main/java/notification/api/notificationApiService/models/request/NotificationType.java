package notification.api.notificationApiService.models.request;

public enum NotificationType {
    EMAIL("EMAIL"),
    WEBHOOK("WEBHOOK"),
    SMS("SMS");
    private final String value;
    NotificationType(final String value) {
        this.value = value;
    }
}
