package com.example.ChatApplication.Controller;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import com.example.ChatApplication.Model.ChatMessage;
import com.example.ChatApplication.Model.Users;
import com.example.ChatApplication.Security.RSAUtil;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ChatController {

    @MessageMapping("/sendMessage")
    @SendTo("/topic/messages")
    public ChatMessage sendMessage(ChatMessage message) {
        // Encrypt & decrypt to simulate secure transmission
        String encrypted = RSAUtil.encrypt(message.getContent());
        String decrypted = RSAUtil.decrypt(encrypted);
        message.setContent(decrypted);
        return message;
    }

    @GetMapping("/chat")
    public String showChatPage(Model model, HttpSession session) {
        Users loggedUser = (Users) session.getAttribute("loggedUser");
        if (loggedUser == null) {
            return "redirect:/login";
        }
        model.addAttribute("fullName", loggedUser.getFullName());
        return "chat";
    }
}
