package notification.api.notificationApiService.models.request;

import lombok.Data;

import java.util.Map;

@Data
public class InjestTopicDto {
    private String tenantId;
    private Long createdAt;
    private String requestId;
    private String templateId;
    private Map<String, Object> messageVariables;
    private NotificationType notificationType;
}
