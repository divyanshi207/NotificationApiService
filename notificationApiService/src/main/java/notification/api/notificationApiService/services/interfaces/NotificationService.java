package notification.api.notificationApiService.services.interfaces;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import notification.api.notificationApiService.models.request.SendNotificationRequest;
import org.springframework.stereotype.Service;

public interface NotificationService {

    void sendNotification(SendNotificationRequest sendNotificationRequest);
}
