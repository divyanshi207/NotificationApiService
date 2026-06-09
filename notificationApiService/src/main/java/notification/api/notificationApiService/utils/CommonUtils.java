package notification.api.notificationApiService.utils;

import org.springframework.util.ObjectUtils;

public final class CommonUtils {

    public static Boolean isNotEmpty(final Object object){
        return !ObjectUtils.isEmpty(object);
    }

    public static Boolean isEmpty(final Object object){
        return ObjectUtils.isEmpty(object);
    }
}
