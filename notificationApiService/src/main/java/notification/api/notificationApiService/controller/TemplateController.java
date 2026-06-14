package notification.api.notificationApiService.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import notification.api.notificationApiService.models.request.CreateTemplateRequest;
import notification.api.notificationApiService.models.request.TemplateFilterRequest;
import notification.api.notificationApiService.models.response.FilterTemplateResponse;
import notification.api.notificationApiService.models.response.TemplateResponse;
import notification.api.notificationApiService.services.interfaces.TemplateService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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
    @GetMapping("/filter")
    public ResponseEntity<FilterTemplateResponse> filterTemplate(@ModelAttribute TemplateFilterRequest request) {
        return ResponseEntity.ok(templateService.filterTemplate(request));
    }

//    public ResponseEntity<FilterTemplateResponse> filterTemplate(TemplateFilterRequest request){
//        return ResponseEntity.ok((FilterTemplateResponse) templateService.filterTemplate(request));
//    }
}
