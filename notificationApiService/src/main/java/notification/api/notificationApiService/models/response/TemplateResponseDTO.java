package notification.api.notificationApiService.models.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import notification.api.notificationApiService.models.entity.Template;
import org.springframework.beans.BeanUtils;

import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TemplateResponseDTO {
    private String id;
    private String name;
    private Map<String,String> templateVariables;

    public TemplateResponseDTO(final Template template) {
        BeanUtils.copyProperties(template,this);
        setId(template.getId().toString());
    }
}
