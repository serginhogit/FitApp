package prade.fitapp.ia

import org.springframework.ai.chat.client.ChatClient
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1/ia/chat")
class ChatControlador(val cliente: ChatClient.Builder) {
    @GetMapping
    fun chat(): String? = cliente.build().prompt().user("Hola, ¿que tal estas?").call().content()
}