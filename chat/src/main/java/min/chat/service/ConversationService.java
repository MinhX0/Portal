package min.chat.service;

import lombok.RequiredArgsConstructor;
import min.chat.entity.Conversation;
import min.chat.repository.ConversationRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ConversationService {
    private final ConversationRepository repository;

    public Conversation getOrCreate(String user1, String user2){
        String a = user1.compareTo(user2) <= 0 ? user1 : user2;
        String b = user1.compareTo(user2) <= 0 ? user2 : user1;
        String pairKey = a + ":" + b;
        Optional<Conversation> existing = repository.findByPairKey(pairKey);
        return existing.orElseGet(() -> {
            Conversation c = Conversation.builder().userAId(a).userBId(b).build();
            c.prePersist();
            return repository.save(c);
        });
    }
}
