package min.chat.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
import min.chat.entity.Conversation;
import min.chat.service.ConversationService;

@RestController
@RequestMapping("/api/chat/conversations")
@RequiredArgsConstructor
public class ConversationController {
    private final ConversationService conversationService;
    private final RestTemplate restTemplate = new RestTemplate();

    @Value("${services.identity.base-url:http://localhost:8080/identity}")
    private String identityBaseUrl;

    record CreateConversationRequest(String user1, String user2) {}

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Conversation create(@RequestBody CreateConversationRequest req){
        validateUsers(req.user1(), req.user2());
        return conversationService.getOrCreate(req.user1(), req.user2());
    }

    private void validateUsers(String u1, String u2){
        if (u1 == null || u2 == null || u1.isBlank() || u2.isBlank()) {
            throw new IllegalArgumentException("user ids required");
        }
        try {
            restTemplate.getForEntity(identityBaseUrl + "/api/users/" + u1, Void.class);
            restTemplate.getForEntity(identityBaseUrl + "/api/users/" + u2, Void.class);
        } catch (RestClientException ex){
            throw new IllegalArgumentException("User not found in identity service");
        }
    }
}

