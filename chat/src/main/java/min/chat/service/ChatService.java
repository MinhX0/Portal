package min.chat.service;

import lombok.RequiredArgsConstructor;
import min.chat.entity.ChatMessage;
import min.chat.repository.ChatMessageRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ChatService {
    private final ChatMessageRepository repository;

    public ChatMessage save(ChatMessage message) {
        message.prePersist();
        return repository.save(message);
    }

    public Page<ChatMessage> history(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return repository.findAll(pageable);
    }

    public Page<ChatMessage> historyForConversation(String conversationId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return repository.findByConversationIdOrderByCreatedAtAsc(conversationId, pageable);
    }
}
