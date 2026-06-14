package notification.api.notificationApiService.models.request;


import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.Map;

@Data
public class CreateUpdateTemplateRequest {

    @NotBlank(message = "Name is required ")
    private String name;
    private Map<String,String> templateVariables;
    @NotBlank(message = "Message is required ")
    private String messageTemplate;
}
