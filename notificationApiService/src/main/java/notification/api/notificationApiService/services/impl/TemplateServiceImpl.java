package notification.api.notificationApiService.services.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import notification.api.notificationApiService.dao.interfaces.TemplateDao;
import notification.api.notificationApiService.exception.ValidationException;
import notification.api.notificationApiService.models.context.NotificationContext;
import notification.api.notificationApiService.models.context.NotificationContextHolder;
import notification.api.notificationApiService.models.entity.Template;
import notification.api.notificationApiService.models.request.CreateTemplateRequest;
import notification.api.notificationApiService.models.request.TemplateFilterRequest;
import notification.api.notificationApiService.models.response.FilterTemplateResponse;
import notification.api.notificationApiService.models.response.TemplateResponse;
import notification.api.notificationApiService.models.response.TemplateResponseDTO;
import notification.api.notificationApiService.services.interfaces.TemplateService;
import notification.api.notificationApiService.utils.CommonUtils;
import org.apache.catalina.LifecycleState;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

import static notification.api.notificationApiService.constants.ErrorConstants.TEMPLATE_ALREADY_EXISTS_ERROR;

@Service
@Log4j2
@RequiredArgsConstructor
class TemplateServiceImpl implements TemplateService {

    private final TemplateDao templateDao;
    @Override
    public TemplateResponse createTemplate(CreateTemplateRequest request) {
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

//    public FilterTemplateResponse filterTemplate(TemplateFilterRequest request) {
//        Page<Template> templates=templateDao.filterTemplate(request.buildSearch(), request.getPageRequest());
//        List<TemplateResponseDTO> data=templates.stream().map(TemplateResponseDTO::new).toList();
//
//        return new FilterTemplateResponse(data, templates.hasNext(), templates.getTotalElements());
//    }


}
