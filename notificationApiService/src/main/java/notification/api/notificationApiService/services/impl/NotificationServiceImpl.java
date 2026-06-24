package notification.api.notificationApiService.services.impl;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import notification.api.notificationApiService.constants.ErrorConstants;
import notification.api.notificationApiService.dao.interfaces.TemplateDao;
import notification.api.notificationApiService.exception.ValidationException;
import notification.api.notificationApiService.models.entity.Template;
import notification.api.notificationApiService.models.request.InjestTopicDto;
import notification.api.notificationApiService.models.request.SendNotificationRequest;
import notification.api.notificationApiService.pubsub.publisher.GenericPublisher;
import notification.api.notificationApiService.services.interfaces.NotificationService;
import notification.api.notificationApiService.utils.CommonUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationServiceImpl implements NotificationService {
    private final TemplateDao templateDao;
    private final GenericPublisher  publisher;

    @Override
    public void sendNotification(final SendNotificationRequest sendNotificationRequest) {
        Optional<Template> byTenantIdandId= templateDao.findTenantIdandId(CommonUtils.getTenantId(),sendNotificationRequest.getTemplateId());
        if(byTenantIdandId.isEmpty()){
            //send to audit topic(log)
//            publisher.sendDataToAudit();
            throw new ValidationException(ErrorConstants.TEMPLATE_NOT_EXIST_WITH_ID_ERROR, HttpStatus.BAD_REQUEST.value());
        }
        InjestTopicDto injestTopicDto=new InjestTopicDto();
        injestTopicDto.setTemplateId(sendNotificationRequest.getTemplateId());
        injestTopicDto.setMessageVariables(sendNotificationRequest.getMessageVariables());
        injestTopicDto.setNotificationType(sendNotificationRequest.getNotificationType());
        injestTopicDto.setTenantId(CommonUtils.getTenantId());
        injestTopicDto.setRequestId(CommonUtils.getCurrentTraceId());
        injestTopicDto.setCreatedAt(CommonUtils.getCurrentTimeInMillis());

        publisher.sendDataToIngest(injestTopicDto);
        //publish to injest topic
    }
}
