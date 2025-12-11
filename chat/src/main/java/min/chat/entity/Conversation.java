package min.chat.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Document(collection = "conversations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Conversation {
    @Id
    private String id;

    @Indexed(unique = true, name = "uk_conversation_pair")
    private String pairKey; // computed as min(userA,userB)+":"+max(userA,userB)

    private String userAId;
    private String userBId;

    private Instant createdAt;

    public void prePersist(){
        if (createdAt == null) createdAt = Instant.now();
        if (userAId != null && userBId != null){
            String a = userAId.compareTo(userBId) <= 0 ? userAId : userBId;
            String b = userAId.compareTo(userBId) <= 0 ? userBId : userAId;
            this.pairKey = a + ":" + b;
            this.userAId = a;
            this.userBId = b;
        }
    }
}
