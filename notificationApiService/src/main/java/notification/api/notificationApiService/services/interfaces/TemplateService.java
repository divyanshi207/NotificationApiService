package notification.api.notificationApiService.services.interfaces;

import notification.api.notificationApiService.models.request.CreateUpdateTemplateRequest;
import notification.api.notificationApiService.models.request.TemplateFilterRequest;
import notification.api.notificationApiService.models.request.UpdateTemplateRequest;
import notification.api.notificationApiService.models.response.FilterTemplateResponse;
import notification.api.notificationApiService.models.response.TemplateResponse;
import org.jspecify.annotations.Nullable;


public interface TemplateService {

     TemplateResponse createTemplate(CreateUpdateTemplateRequest request);


    FilterTemplateResponse filterTemplate(TemplateFilterRequest request);

     TemplateResponse updateTemplate(String id, UpdateTemplateRequest request);

    void deleteTemplate(String id);
}
