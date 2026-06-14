package notification.api.notificationApiService.models.context;

public final class NotificationContextHolder {
    private static final ThreadLocal<NotificationContext> CONTEXT = new ThreadLocal<>();

    public static void setContext(NotificationContext context) {
        CONTEXT.set(context);
    }
    public static NotificationContext getContext() {
        return CONTEXT.get();
    }
    public static void clearContext() {
        CONTEXT.remove();
    }
    public static void ignoreTenantIdInjection(){
        String tenantId=CONTEXT.get().tenantId();
        CONTEXT.set(new NotificationContext(tenantId, true ));
    }
    public static void ignoreTenantIdInjection(final boolean input){
        String tenantId=CONTEXT.get().tenantId();
        CONTEXT.set(new NotificationContext(tenantId,input));
    }
}
