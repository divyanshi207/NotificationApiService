package notification.api.notificationApiService.models.response;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import notification.api.notificationApiService.models.entity.Template;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TemplateResponse {
    private String id;
    private String name;

    public TemplateResponse(final Template template) {
        setId(template.getId().toString());
        setName(template.getName());
    }
}
