package notification.api.notificationApiService.controller.notification;

import lombok.RequiredArgsConstructor;
import notification.api.notificationApiService.models.request.SendNotificationRequest;
import notification.api.notificationApiService.services.interfaces.NotificationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/notification")
public class NotificationController {

    private final NotificationService notificationService;

    @PostMapping
    public ResponseEntity<String> sendNotification(@RequestBody SendNotificationRequest sendNotificationRequest) {
        notificationService.sendNotification(sendNotificationRequest);
        return ResponseEntity.ok().body("Notification sent successfully.");
    }

}
