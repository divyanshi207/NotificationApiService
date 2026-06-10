package notification.api.notificationApiService.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import notification.api.notificationApiService.models.request.CreateTemplateRequest;
import notification.api.notificationApiService.models.response.TemplateResponse;
import notification.api.notificationApiService.services.interfaces.TemplateService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/template")
@RequiredArgsConstructor
public class TemplateController {
    private final TemplateService templateService;

    @PostMapping
    public ResponseEntity<TemplateResponse> createTemplate(@Valid @RequestBody CreateTemplateRequest request){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(templateService.createTemplate(request));
    }
}
