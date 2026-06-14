package notification.api.notificationApiService.models.request;


import lombok.Data;
import notification.api.notificationApiService.exception.ValidationException;
import notification.api.notificationApiService.models.context.NotificationContextHolder;
import notification.api.notificationApiService.utils.CommonUtils;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import java.lang.reflect.Field;
import java.util.Optional;
import java.util.UUID;

@Data
public abstract class BaseSearchDTO<T> {
    private Integer page;
    private Integer size;
    private SortRequest sortRequest;

    public PageRequest getPageRequest() {
        Sort sort= Optional.ofNullable(sortRequest)
                .filter(CommonUtils::isNotEmpty)
                .filter(req-> CommonUtils.isNotEmpty(req.getSortKey())&& CommonUtils.isNotEmpty(req.getSortType()))
                .filter(req ->{
                    try {
                        this.getClass().getDeclaredField(req.getSortKey());
                        return true;
                    } catch (NoSuchFieldException e) {
                        throw new ValidationException("Invalid sort key", HttpStatus.BAD_REQUEST.value());
                    }
                }).map(req -> Sort.by(Sort.Direction.fromString(req.getSortType().getValue()), req.getSortKey()))
                .orElse(Sort.by(Sort.Direction.DESC,"createdAt"));
        return PageRequest.of(Optional.ofNullable(page).orElse(0)
                ,Optional.ofNullable(size).orElse(10),sort);
    }

    public Example<T> buildSearch()  {
        try{
            Class<T> tClass=getEntity();
            T instance=tClass.getDeclaredConstructor().newInstance();

            injectTenantId(instance);

            for(Field dtoField:  this.getClass().getDeclaredFields()){
                dtoField.setAccessible(true);
                Object fieldValue=dtoField.get(this);
                if(CommonUtils.isNotEmpty(fieldValue)){
                    Field entityfield=getField(tClass,dtoField.getName());
                    entityfield.setAccessible(true);
                    entityfield.set(instance,fieldValue);
                }
            }
            ExampleMatcher matcher=ExampleMatcher
                    .matchingAll().withIgnoreCase().withIgnoreNullValues();
            return Example.of(instance,matcher);
        }catch (Exception e){
            throw new ValidationException("Error while building serach", HttpStatus.BAD_REQUEST.value());

        }

    }

    private void injectTenantId( final Object instance) {
        if(NotificationContextHolder.getContext().ignoreTenantId()){
            System.out.println("Ignoring injectTenantId");
            return ;
        }
        try {
            Field tenantId= getField(instance.getClass(),"tenantId");
            tenantId.setAccessible(true);
            tenantId.set(instance, UUID.fromString(CommonUtils.getTenantId()));
        } catch (IllegalAccessException e) {
            throw new ValidationException("Invalid tenant id", HttpStatus.BAD_REQUEST.value());
        }

    }

    public Field getField(final Class<?> tClass, final String fieldName) {
        Class<?> clazz = tClass;
        while (clazz != null) {
            try {
                return clazz.getDeclaredField((fieldName));
            }catch (Exception e){
                clazz=clazz.getSuperclass();

            }
        }
        return null;
    }
    public abstract Class<T> getEntity();

}
