package notification.api.notificationApiService.services.interfaces;

import notification.api.notificationApiService.models.request.CreateTemplateRequest;
import notification.api.notificationApiService.models.request.TemplateFilterRequest;
import notification.api.notificationApiService.models.response.FilterTemplateResponse;
import notification.api.notificationApiService.models.response.TemplateResponse;
import org.springframework.http.ProblemDetail;


public interface TemplateService {

     TemplateResponse createTemplate(CreateTemplateRequest request);


    FilterTemplateResponse filterTemplate(TemplateFilterRequest request);
}
