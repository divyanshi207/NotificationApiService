package notification.api.notificationApiService.utils;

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
}
