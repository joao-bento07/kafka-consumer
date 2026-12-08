
package com.example.kafka_producer.controller;

import com.example.kafka_producer.producer.MensagemProducer;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/mensagens")
public class MensagemController {

    private final MensagemProducer mensagemProducer;

    public MensagemController(MensagemProducer mensagemProducer) {
        this.mensagemProducer = mensagemProducer;
    }

    @PostMapping
    public ResponseEntity<String> enviarMensagem(
            @RequestBody String mensagem) {

        mensagemProducer.enviarMensagem(mensagem);

        return ResponseEntity.ok(
                "Mensagem enviada com sucesso para o Kafka!"
        );
    }
}
