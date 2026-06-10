package notification.api.notificationApiService.dao.interfaces;

import notification.api.notificationApiService.models.entity.Template;

import java.util.Optional;

public interface TemplateDao {
    Optional<Template> findByTenantIdAndName(final String tenantId, final String tenantName);

    Template save(Template template);
}
