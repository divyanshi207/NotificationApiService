package notification.api.notificationApiService.dao.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import notification.api.notificationApiService.dao.interfaces.TemplateDao;
import notification.api.notificationApiService.dao.repository.TemplateRepository;
import notification.api.notificationApiService.models.entity.Template;
import notification.api.notificationApiService.services.interfaces.CacheService;
import notification.api.notificationApiService.utils.CommonUtils;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;
import java.util.function.Supplier;


@Service
@RequiredArgsConstructor
@Log4j2
class TemplateDaoImpl implements TemplateDao {
    private final TemplateRepository templateRepository;
    private final CacheService cacheService;

    @Override
    public Optional<Template> findByTenantIdAndName(final String tenantId, final String tenantName) {
        return cacheService.getByName(tenantId,tenantName,Template.class).or(()->{
            return templateRepository.findByNameIgnoreCaseAndTenantId(tenantName, UUID.fromString(tenantId))
                    .map(template ->  {
                cacheService.putByName(tenantId,tenantName,template);
                return template;
            });
        });
    }

    @Override
    public Template save(final Template template) {
        cacheService.putById(template.getTenantId().toString(), template.getName(),template);
        cacheService.putById(template.getTenantId().toString(), template.getId().toString(),template);
        return templateRepository.save(template);
    }

    @Override
    public Page<Template> filterTemplate(final Example<Template> templateExample,final PageRequest pageRequest) {
        return templateRepository.findAll(templateExample, pageRequest);
    }

    @Override
    public Optional<Template> findTenantIdandId(final String tenantId,final String id) {
        return cacheService.getById(tenantId,id,Template.class).or(()->{
            return templateRepository.findByIdAndTenantId(UUID.fromString(id),UUID.fromString(tenantId)).map(template -> {
                cacheService.putById(tenantId,id,template);
                return template;
            });
        });
    }

    @Override
    public void deleteById(String id, final Supplier<? extends Throwable> throwable) {
        findByTenantIdAndName(CommonUtils.getTenantId(), id).ifPresentOrElse(template -> {
            cacheService.deleteById(template.getTenantId().toString(), template.getName());
            cacheService.deleteById(template.getTenantId().toString(), template.getId().toString());
            templateRepository.deleteById(UUID.fromString(id));
        },()->{
            if(CommonUtils.isNotEmpty(throwable)){
                throwable.get();
            }
        });
    }
}
