package notification.api.notificationApiService.pubsub.impl;

import notification.api.notificationApiService.pubsub.interfaces.RabbitMQProvider;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;

@Service
@ConditionalOnProperty(value = "messaging.providers.rabbitmq.enabled",havingValue = "true")

class RabbitMQProviderImpl implements RabbitMQProvider {
    @Override
    public boolean sendNotification(String topic, String message) {
        return false;
    }
}
