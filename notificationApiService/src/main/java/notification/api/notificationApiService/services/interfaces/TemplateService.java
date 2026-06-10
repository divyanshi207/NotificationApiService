package notification.api.notificationApiService.services.interfaces;

import notification.api.notificationApiService.models.request.CreateTemplateRequest;
import notification.api.notificationApiService.models.response.TemplateResponse;


public interface TemplateService {

     TemplateResponse createTemplate(CreateTemplateRequest request);
}
