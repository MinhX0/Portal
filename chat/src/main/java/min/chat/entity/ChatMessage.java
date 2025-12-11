package min.chat.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "chat_messages")
public class ChatMessage {
    public enum MessageType { CHAT, JOIN, LEAVE }

    @Id
    private String id;

    private MessageType type;

    private String content;

    private String sender;

    @Indexed(name = "idx_chat_messages_conversation")
    private String conversationId;

    @Indexed(name = "idx_chat_messages_created_at")
    private Instant createdAt;

    public void prePersist() {
        if (createdAt == null) createdAt = Instant.now();
    }
}
