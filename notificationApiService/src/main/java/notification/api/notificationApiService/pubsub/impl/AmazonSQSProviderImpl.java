package notification.api.notificationApiService.pubsub.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import notification.api.notificationApiService.pubsub.interfaces.AmazonSQSProvider;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
@ConditionalOnProperty(value = "messaging.providers.aws.enabled",havingValue = "true")
 class AmazonSQSProviderImpl implements AmazonSQSProvider {
    @Override
    public boolean sendNotification(String topic, String message) {
        log.info("sending notification using awssqs provider");
        log.info("Sending notification to topic {} with message {}", topic, message);
        return false;
    }
}
