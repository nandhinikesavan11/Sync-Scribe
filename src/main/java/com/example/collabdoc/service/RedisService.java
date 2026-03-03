package com.example.collabdoc.service;

import com.example.collabdoc.model.dto.OperationDto;
import com.example.collabdoc.util.Constants;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class RedisService {

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    public void saveDelta(String docId, OperationDto operation) {
        String key = Constants.REDIS_DOC_PREFIX + docId;
        redisTemplate.opsForList().rightPush(key, operation);
    }

    public List<OperationDto> getDeltas(String docId) {
        String key = Constants.REDIS_DOC_PREFIX + docId;
        List<Object> objects = redisTemplate.opsForList().range(key, 0, -1);
        if (objects == null)
            return List.of();
        return objects.stream()
                .map(obj -> (OperationDto) obj)
                .collect(Collectors.toList());
    }

    public void clearDeltas(String docId) {
        String key = Constants.REDIS_DOC_PREFIX + docId;
        redisTemplate.delete(key);
    }

    public void updateCursor(String docId, String userId, Object cursor) {
        String key = Constants.REDIS_CURSOR_PREFIX + docId;
        redisTemplate.opsForHash().put(key, userId, cursor);
    }

    public Object getCursors(String docId) {
        String key = Constants.REDIS_CURSOR_PREFIX + docId;
        return redisTemplate.opsForHash().entries(key);
    }

    public void publishUpdate(String docId, OperationDto operation) {
        redisTemplate.convertAndSend("doc-updates", operation);
    }
}
