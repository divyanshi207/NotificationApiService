package notification.api.notificationApiService.models.request;


import lombok.Data;
import lombok.EqualsAndHashCode;
import notification.api.notificationApiService.models.entity.Template;

@Data
@EqualsAndHashCode(callSuper=true)
public class TemplateFilterRequest extends BaseSearchDTO<Template> {
    private String name;

    @Override
    public Class<Template> getEntity() {
        return Template.class;
    }
}
