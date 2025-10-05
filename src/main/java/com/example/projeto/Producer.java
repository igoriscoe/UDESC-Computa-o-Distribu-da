package com.example.projeto;

import com.rabbitmq.client.*;
import java.nio.charset.StandardCharsets;

public class Producer {
    public static void main(String[] args) throws Exception {
        String url = "amqps://qlamkxvd:1mZOvAepcvAnK_nwCcZGVJxR-QO9V8Dc@jackal.rmq.cloudamqp.com/qlamkxvd";
        ConnectionFactory factory = new ConnectionFactory();
        factory.setUri(url);
        try (
            Connection conn = factory.newConnection();
            Channel ch = conn.createChannel()
        ) {
            boolean durable = true;
            ch.queueDeclare("hello", durable, false, false, null);
            String message = "Olá, Igor Rismo Coelho!";
            ch.basicPublish("", "hello",
                MessageProperties.PERSISTENT_TEXT_PLAIN,
                message.getBytes(StandardCharsets.UTF_8));
            System.out.println(" [x] Enviada a mensagem: '" + message + "'");
        }
    }
}