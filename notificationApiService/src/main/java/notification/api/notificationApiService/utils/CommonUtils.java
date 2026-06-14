package notification.api.notificationApiService.utils;

import notification.api.notificationApiService.models.context.NotificationContextHolder;
import org.springframework.util.ObjectUtils;

import java.util.Calendar;
import java.util.UUID;

public final class CommonUtils {

    public static final Calendar CALENDAR = Calendar.getInstance();
    public static long getCurrentTimeInMillis() {
        return CALENDAR.getTimeInMillis();
    }

    public static Boolean isNotEmpty(final Object object){
        return !ObjectUtils.isEmpty(object);
    }

    public static Boolean isEmpty(final Object object){
        return ObjectUtils.isEmpty(object);
    }
    public static UUID generateUUID() {
        return UUID.randomUUID();
    }

    public static String getTenantId() {
        return NotificationContextHolder.getContext().tenantId();
    }
}
