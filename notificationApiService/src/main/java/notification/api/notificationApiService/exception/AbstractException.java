package notification.api.notificationApiService.exception;

public interface AbstractException {
    int getStatusCode();
    String getErrorMessage();
}
