package notification.api.notificationApiService.pubsub.publisher;


import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import notification.api.notificationApiService.config.ApplicationProperties;
import notification.api.notificationApiService.exception.ValidationException;
import notification.api.notificationApiService.pubsub.fallback.GenericFallbackPublisher;
import notification.api.notificationApiService.pubsub.primary.GenericProvider;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

@Slf4j
@Service
@RequiredArgsConstructor
class GenericPublisherImpl implements GenericPublisher{
    private final List<GenericProvider> genericProviders;
    private final List<GenericFallbackPublisher> fallbackPublishers;
    private ObjectMapper mapper;
    private ApplicationProperties applicationProperties;

    @Override
    public void sendDataToIngest(final Object data) {
        sendNotification(applicationProperties.getIngestTopic(),convertDataToString(data));
    }

    @Override
    public void sendDataToAudit(final Object data) {
        sendNotification(applicationProperties.getAuditTopic(),convertDataToString(data));
    }


    AtomicBoolean isFailure=new AtomicBoolean(false);

    @Override
    public void sendNotification(final String topic,final String message){
        log.info("Sending notification using provider '{}'",genericProviders);
        genericProviders.forEach(provider ->{
            boolean result=provider.sendNotification(topic,message);
            if(!isFailure.get()){
                isFailure.set(result);
            }
            if(result){
                log.info("Successfully sent notification to topic '{}'",provider.getClass().getSimpleName());
            }
            else{
                log.info("Failed to send notification to topic '{}'",provider.getClass().getSimpleName());
            }
        });
        fallbackPublishers.forEach(fallback ->{
            boolean result= fallback.sendNotification(topic,message);
            if(result){
                isFailure.set(true);
                log.info("Successfully sent notification to topic '{}'",fallback.getClass().getSimpleName());
            }
            else{
                log.info("Failed to send notification to topic '{}'",fallback.getClass().getSimpleName());
            }
        });
    }

    public String convertDataToString(final Object data){
        try {
            return mapper.writeValueAsString(data);
        } catch (JsonProcessingException e) {
            throw new ValidationException("Error while parsing obj", HttpStatus.INTERNAL_SERVER_ERROR.value());
        }
    }
}
