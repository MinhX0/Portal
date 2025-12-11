package min.chat.dto;

import lombok.Data;

@Data
public class ChatMessageDto {
    private String conversationId;
    private String sender;
    private String content;
    private String type; // CHAT or JOIN or LEAVE
    private Long createdAt; // epoch millis
}

