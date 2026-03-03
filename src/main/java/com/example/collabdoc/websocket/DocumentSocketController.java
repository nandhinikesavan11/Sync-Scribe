package com.example.collabdoc.websocket;

import com.example.collabdoc.model.dto.OperationDto;
import com.example.collabdoc.service.OTService;
import com.example.collabdoc.service.RedisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class DocumentSocketController {

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    @Autowired
    private RedisService redisService;

    @Autowired
    private OTService otService;

    @MessageMapping("/doc/{id}/edit")
    public void handleEdit(@DestinationVariable String id, @Payload OperationDto operation) {
        // 1. Get current deltas from Redis to see if we need to rebase
        List<OperationDto> history = redisService.getDeltas(id);

        // 2. Filter history to only include ops with version >= incoming op version
        List<OperationDto> concurrentOps = history.stream()
                .filter(op -> op.getVersion() >= operation.getVersion())
                .toList();

        // 3. Rebase the incoming operation against concurrent ones
        OperationDto transformedOp = otService.rebase(operation, concurrentOps);

        if (transformedOp != null) {
            // 4. Update the version to current history size
            transformedOp.setVersion(history.size());

            // 5. Save to Redis
            redisService.saveDelta(id, transformedOp);

            // 6. Broadcast to all users in this document
            messagingTemplate.convertAndSend("/topic/doc/" + id + "/updates", transformedOp);
        }
    }

    @MessageMapping("/doc/{id}/cursor")
    public void handleCursor(@DestinationVariable String id, @Payload Object cursorInfo) {
        // cursorInfo expected to contain userId and (x, y) coordinates
        // For simplicity, we just broadcast it back
        messagingTemplate.convertAndSend("/topic/doc/" + id + "/presence", cursorInfo);
    }
}
