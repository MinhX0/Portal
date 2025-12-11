package min.chat.controller;

import lombok.RequiredArgsConstructor;
import min.chat.dto.ChatMessageDto;
import min.chat.entity.ChatMessage;
import min.chat.service.ChatService;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessageHeaderAccessor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import java.time.Instant;

@Controller
@RequiredArgsConstructor
public class ChatController {
    private final ChatService chatService;
    private final SimpMessagingTemplate messagingTemplate;

    @MessageMapping("/chat.sendMessage")
    public void sendMessage(@Payload ChatMessageDto dto) {
        ChatMessage msg = toEntity(dto, ChatMessage.MessageType.CHAT);
        ChatMessage saved = chatService.save(msg);
        String destination = destinationFor(saved.getConversationId());
        messagingTemplate.convertAndSend(destination, toDto(saved));
    }

    @MessageMapping("/chat.addUser")
    public void addUser(@Payload ChatMessageDto dto,
                               SimpMessageHeaderAccessor headerAccessor) {
        if (headerAccessor.getSessionAttributes() != null) {
            headerAccessor.getSessionAttributes().put("username", dto.getSender());
        }
        ChatMessage msg = toEntity(dto, ChatMessage.MessageType.JOIN);
        ChatMessage saved = chatService.save(msg);
        String destination = destinationFor(saved.getConversationId());
        messagingTemplate.convertAndSend(destination, toDto(saved));
    }

    private ChatMessage toEntity(ChatMessageDto dto, ChatMessage.MessageType type){
        ChatMessage m = new ChatMessage();
        m.setConversationId(dto.getConversationId());
        m.setSender(dto.getSender());
        m.setContent(dto.getContent());
        m.setType(type);
        m.setCreatedAt(Instant.now());
        return m;
    }

    private ChatMessageDto toDto(ChatMessage m){
        ChatMessageDto dto = new ChatMessageDto();
        dto.setConversationId(m.getConversationId());
        dto.setSender(m.getSender());
        dto.setContent(m.getContent());
        dto.setType(m.getType() != null ? m.getType().name() : null);
        dto.setCreatedAt(m.getCreatedAt() != null ? m.getCreatedAt().toEpochMilli() : null);
        return dto;
    }

    private String destinationFor(String convId){
        return convId != null ? "/topic/conversations/" + convId : "/topic/public";
    }
}
