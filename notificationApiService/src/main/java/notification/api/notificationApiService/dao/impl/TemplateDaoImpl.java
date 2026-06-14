package notification.api.notificationApiService.dao.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import notification.api.notificationApiService.dao.interfaces.TemplateDao;
import notification.api.notificationApiService.dao.repository.TemplateRepository;
import notification.api.notificationApiService.models.entity.Template;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;


@Service
@RequiredArgsConstructor
@Log4j2
class TemplateDaoImpl implements TemplateDao {
    private final TemplateRepository templateRepository;

    @Override
    public Optional<Template> findByTenantIdAndName(final String tenantId, final String tenantName) {
        return templateRepository.findByNameIgnoreCaseAndTenantId(tenantName, UUID.fromString(tenantId));
    }

    @Override
    public Template save(final Template template) {
        return templateRepository.save(template);
    }

    @Override
    public Page<Template> filterTemplate(final Example<Template> templateExample,final PageRequest pageRequest) {
        return templateRepository.findAll(templateExample, pageRequest);
    }

    @Override
    public Optional<Template> findTenantIdandId(final String tenantId,final String id) {
        return templateRepository.findByIdAndTenantId(UUID.fromString(id),UUID.fromString(tenantId));
    }

    @Override
    public void deleteById(String id) {
        templateRepository.deleteById(UUID.fromString(id));
    }
}
