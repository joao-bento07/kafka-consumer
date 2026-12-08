
package com.example.kafka_producer.producer;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class MensagemProducer {

    private static final String TOPICO = "topico-mensagens";

    private final KafkaTemplate<String, String> kafkaTemplate;

    public MensagemProducer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void enviarMensagem(String mensagem) {

        kafkaTemplate.send(TOPICO, mensagem);

        System.out.println("Mensagem enviada: " + mensagem);
    }
}
