package notification.api.notificationApiService.pubsub.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import notification.api.notificationApiService.pubsub.interfaces.KafkaProvider;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
@ConditionalOnProperty(value = "messaging.providers.kafka.enabled",havingValue = "true")
 class KafkaProviderImpl implements KafkaProvider {
    private final KafkaTemplate<String,String> kafkaTemplate;
    @Override
    public boolean sendNotification(String topic, String message) {
        log.info("Sending notification using kafka topic {}", topic);
        log.info("Publishing Data to topic {} with message {}", topic, message);
        try{
            kafkaTemplate.send(topic, message);
            log.info("Data published to topic {} with message {}", topic, message);
            return true;
        }catch(Exception e){
            log.info("Error while publishing Data to topic {} with message {} with Error {}", topic, message, e);
            return false;
        }
    }
}
