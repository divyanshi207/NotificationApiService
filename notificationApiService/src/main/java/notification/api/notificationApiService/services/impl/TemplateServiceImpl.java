package notification.api.notificationApiService.services.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import notification.api.notificationApiService.dao.interfaces.TemplateDao;
import notification.api.notificationApiService.exception.ValidationException;
import notification.api.notificationApiService.models.context.NotificationContext;
import notification.api.notificationApiService.models.context.NotificationContextHolder;
import notification.api.notificationApiService.models.entity.Template;
import notification.api.notificationApiService.models.request.CreateUpdateTemplateRequest;
import notification.api.notificationApiService.models.request.TemplateFilterRequest;
import notification.api.notificationApiService.models.request.UpdateTemplateRequest;
import notification.api.notificationApiService.models.response.FilterTemplateResponse;
import notification.api.notificationApiService.models.response.TemplateResponse;
import notification.api.notificationApiService.models.response.TemplateResponseDTO;
import notification.api.notificationApiService.services.interfaces.TemplateService;
import notification.api.notificationApiService.utils.CommonUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static notification.api.notificationApiService.constants.ErrorConstants.TEMPLATE_ALREADY_EXISTS_ERROR;
import static notification.api.notificationApiService.constants.ErrorConstants.TEMPLATE_NOT_EXIST_WITH_ID_ERROR;

@Service
@Log4j2
@RequiredArgsConstructor
class TemplateServiceImpl implements TemplateService {

    private final TemplateDao templateDao;
    @Override
    public TemplateResponse createTemplate(CreateUpdateTemplateRequest request) {
       NotificationContext context= NotificationContextHolder.getContext();
       templateDao.findByTenantIdAndName(context.tenantId(), request.getName()).ifPresent(Template ->{
           throw new ValidationException(TEMPLATE_ALREADY_EXISTS_ERROR, HttpStatus.BAD_REQUEST.value());
       });

       Template template = new Template();
       template.setId(CommonUtils.generateUUID());
       template.setTenantId(UUID.fromString(context.tenantId()));
       BeanUtils.copyProperties(request, template);
       template.entityCreated();
       templateDao.save(template);
        return new TemplateResponse(template);
    }

    @Override
    public FilterTemplateResponse filterTemplate(TemplateFilterRequest request) {
        //if this will be on then tenant-id will be ignored and if you comment this out then without correct tenant-id you cannot access it.
        NotificationContextHolder.ignoreTenantIdInjection();
        Page<Template> templates = templateDao.filterTemplate(
                request.buildSearch(),
                request.getPageRequest()
        );

        List<TemplateResponseDTO> data = templates.getContent()
                .stream()
                .map(TemplateResponseDTO::new)
                .toList();

        return new FilterTemplateResponse(
                data,
                templates.hasNext(),
                templates.getTotalElements()
        );
    }

    @Override
    public TemplateResponse updateTemplate(String id, UpdateTemplateRequest request) {
        Template template = getTemplateforCurrentTenant(id);
        if(CommonUtils.isNotEmpty(request.getName())){
            NotificationContext context= NotificationContextHolder.getContext();
            templateDao.findByTenantIdAndName(context.tenantId(), request.getName()).ifPresent(T ->{
                throw new ValidationException(TEMPLATE_ALREADY_EXISTS_ERROR, HttpStatus.BAD_REQUEST.value());
            });
            template.setName(request.getName());
        }
        if(CommonUtils.isNotEmpty(request.getMessageTemplate())) {
            template.setMessageTemplate(request.getMessageTemplate());
        }
        if(CommonUtils.isNotEmpty(request.getTemplateVariables())){
            template.setTemplateVariables(request.getTemplateVariables());
        }
        templateDao.save(template);
        return new TemplateResponse(template);
    }

    @Override
    public void deleteTemplate(final String id) {
        getTemplateforCurrentTenant(id);
        templateDao.deleteById(id,()->{
            throw new ValidationException(TEMPLATE_NOT_EXIST_WITH_ID_ERROR, HttpStatus.BAD_REQUEST.value());
        });
    }

    private Template getTemplateforCurrentTenant(final String id) {
        return templateDao.findTenantIdandId(CommonUtils.getTenantId(), id)
                .orElseThrow(()-> new ValidationException(TEMPLATE_NOT_EXIST_WITH_ID_ERROR,HttpStatus.BAD_REQUEST.value()));
    }

}
