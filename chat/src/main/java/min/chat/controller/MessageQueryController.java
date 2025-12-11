package min.chat.controller;

import lombok.RequiredArgsConstructor;
import min.chat.entity.ChatMessage;
import min.chat.service.ChatService;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chat")
@RequiredArgsConstructor
public class MessageQueryController {
    private final ChatService chatService;

    @GetMapping("/messages")
    public Page<ChatMessage> messages(@RequestParam(defaultValue = "0") int page,
                                      @RequestParam(defaultValue = "50") int size) {
        return chatService.history(page, size);
    }

    @GetMapping("/conversations/{conversationId}/messages")
    public Page<ChatMessage> conversationMessages(@PathVariable String conversationId,
                                                  @RequestParam(defaultValue = "0") int page,
                                                  @RequestParam(defaultValue = "50") int size) {
        return chatService.historyForConversation(conversationId, page, size);
    }
}
