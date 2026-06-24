package notification.api.notificationApiService.pubsub.impl;

import notification.api.notificationApiService.pubsub.interfaces.MQTTProvider;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;

@Service
@ConditionalOnProperty(value = "messaging.providers.mqtt.enabled",havingValue = "true")

class MQTTProviderImpl implements MQTTProvider {
    @Override
    public boolean sendNotification(String topic, String message) {
        return false;
    }
}
