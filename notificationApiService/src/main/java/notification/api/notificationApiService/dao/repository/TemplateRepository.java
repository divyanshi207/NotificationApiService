package notification.api.notificationApiService.dao.repository;

import notification.api.notificationApiService.models.entity.Template;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;
import java.util.UUID;

public interface TemplateRepository extends MongoRepository<Template, UUID> {
    Optional<Template> findByNameIgnoreCaseAndTenantId( String name, UUID tenantId);
    Optional<Template> findByIdAndTenantId(UUID id,UUID tenantId);
}
