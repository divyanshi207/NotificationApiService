package notification.api.notificationApiService.services.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import notification.api.notificationApiService.exception.ValidationException;
import notification.api.notificationApiService.services.interfaces.CacheService;
import org.springframework.data.redis.core.HashOperations;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
class CacheServiceImpl implements CacheService {

    private final RedisTemplate<String, String> redisTemplate;
    private final ObjectMapper objectMapper;


    private String getTenantId(final String tenantId) {
        return "tenant-id".concat(tenantId);
    }

    @Override
    public <T> void putById(final String tenantId, final String id, T value){
        put(tenantId, "BY_ID".concat(id), value);
    }
    @Override
    public <T> void putByName(final String tenantId, final String name, T value){
        put(tenantId, "BY_NAME".concat(name), value);
    }
    private  <T> void put(final String tenantId, final String hashKey, T value){
        try {
            String json= objectMapper.writeValueAsString(tenantId);
            redisTemplate.opsForHash().put(getTenantId(tenantId),hashKey, json);
        } catch (JsonProcessingException e) {
            throw new ValidationException("Error while Caching Data", HttpStatus.BAD_REQUEST.value());
        }
    }
    @Override
    public void deleteById(final String tenantId, final String id){
        delete(tenantId, "BY_ID".concat(id));
    }
    @Override
    public void deleteByName(final String tenantId, final String name){
        delete(tenantId, "BY_NAME".concat(name));
    }
    private void delete(final String tenantId, final String hashKey){
        redisTemplate.opsForHash().delete(getTenantId(tenantId),hashKey);
    }
    @Override
    public <T> Optional<T> getById(final String tenantId, final String id, Class<T> value){
        return get(tenantId, "BY_ID".concat(id), value);
    }
    @Override
    public <T> Optional<T> getByName(final String tenantId, final String name, Class<T> value){
        return get(tenantId, "BY_NAME".concat(name), value);
    }
    private <T> Optional<T> get(final String tenantId, final String hashKey, Class<T> value){
        HashOperations<String, String, String> hash = redisTemplate.opsForHash();
        String json = hash.get(getTenantId(tenantId), hashKey);
        try {
            return Optional.ofNullable(objectMapper.readValue(json, value));
        } catch (JsonProcessingException e) {
            throw new ValidationException("Error while Parsing dat for cache", HttpStatus.BAD_REQUEST.value());
        }
    }
}
