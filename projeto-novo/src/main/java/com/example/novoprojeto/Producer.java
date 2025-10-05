package com.example.novoprojeto;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;
import com.rabbitmq.client.MessageProperties;
import java.nio.charset.StandardCharsets;

public class Producer {
    private static final String EXCHANGE = "demo.fanout";
    
    public static void main(String[] args) throws Exception {
        String url = "amqps://qlamkxvd:1mZOvAepcvAnK_nwCcZGVJxR-QO9V8Dc@jackal.rmq.cloudamqp.com/qlamkxvd";
        if (url == null || url.isBlank()) {
            url = "amqp://guest:guest@localhost:5672/"; // fallback local
        }
        ConnectionFactory factory = new ConnectionFactory();
        factory.setUri(url);
        try (Connection conn = factory.newConnection();
             Channel ch = conn.createChannel()) {
            // 1) cria/garante a exchange fanout (idempotente)
            ch.exchangeDeclare(EXCHANGE, "fanout", true); // durable=true
            String message = "Olá, Igor Rismo Coelho!";
            // 2) publica na exchange fanout (routing key é ignorada nesse tipo)
            ch.basicPublish(EXCHANGE, "", MessageProperties.PERSISTENT_TEXT_PLAIN,
                    message.getBytes(StandardCharsets.UTF_8));
            System.out.println(" [x] Enviada a mensagem: " + message);
        }
    }
}