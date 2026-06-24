package notification.api.notificationApiService.models.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import notification.api.notificationApiService.constants.ErrorConstants;

import java.util.Map;

@Data
public class SendNotificationRequest {

    @NotNull(message = ErrorConstants.TEMPLATE_ID_REQUIRED_ERROR)
    private String templateId;
    private Map<String, Object> messageVariables;
    private NotificationType notificationType;
}
