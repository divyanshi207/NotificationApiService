package notification.api.notificationApiService.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import notification.api.notificationApiService.constants.ApplicationConstants;
import notification.api.notificationApiService.models.context.NotificationContext;
import notification.api.notificationApiService.models.context.NotificationContextHolder;
import notification.api.notificationApiService.utils.CommonUtils;
import org.slf4j.MDC;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

import static notification.api.notificationApiService.constants.ApplicationConstants.X_REQUEST_ID;
import static notification.api.notificationApiService.constants.ApplicationConstants.X_TENANT_ID;

@Component
public class NotificationAuthFilter extends OncePerRequestFilter {
    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        if (isValidApi(request.getRequestURI())) {
            String tenantId = request.getHeader(X_TENANT_ID);
            if(CommonUtils.isEmpty(tenantId)){
                response.setStatus(HttpStatus.UNAUTHORIZED.value());
                response.getWriter().write("Unauthorized Access");
                MDC.put(ApplicationConstants.X_REQUEST_ID, String.valueOf(CommonUtils.generateUUID()));
                response.setHeader(X_REQUEST_ID,String.valueOf(CommonUtils.generateUUID()));
            }
            NotificationContextHolder.setContext(new NotificationContext(tenantId,false));
        }
        filterChain.doFilter(request, response);

        if (isValidApi(request.getRequestURI())){
            NotificationContextHolder.clearContext();
            MDC.clear();
        }

    }
    public boolean isValidApi(final String apiPath){
        return apiPath.startsWith("/api/");
    }
}
