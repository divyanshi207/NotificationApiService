package notification.api.notificationApiService.controller.template;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import notification.api.notificationApiService.models.request.CreateUpdateTemplateRequest;
import notification.api.notificationApiService.models.request.TemplateFilterRequest;
import notification.api.notificationApiService.models.request.UpdateTemplateRequest;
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
    public ResponseEntity<TemplateResponse> createTemplate(@Valid @RequestBody CreateUpdateTemplateRequest request){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(templateService.createTemplate(request));
    }
    @GetMapping
    public ResponseEntity<FilterTemplateResponse> filterTemplate(@ModelAttribute TemplateFilterRequest request) {
        return ResponseEntity.ok(templateService.filterTemplate(request));
    }
    @PatchMapping("/{id}")
    public ResponseEntity<TemplateResponse> updateTemplate(@PathVariable String id,@RequestBody UpdateTemplateRequest request){
        return ResponseEntity.ok(templateService.updateTemplate(id,request));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTemplate(@PathVariable String id){
        templateService.deleteTemplate(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body("Template deleted Successfully ");
    }

}
