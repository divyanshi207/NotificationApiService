package notification.api.notificationApiService.dao.interfaces;

import notification.api.notificationApiService.models.entity.Template;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import java.util.Optional;
import java.util.function.Supplier;

public interface TemplateDao {
    Optional<Template> findByTenantIdAndName(final String tenantId, final String tenantName);

    Template save(Template template);

    Page<Template> filterTemplate(Example<Template> templateExample, PageRequest pageRequest);

    Optional<Template> findTenantIdandId(String tenantId,String id);

//    void deleteById(String id);

    void deleteById(String id, Supplier<? extends Throwable> throwable);
}
