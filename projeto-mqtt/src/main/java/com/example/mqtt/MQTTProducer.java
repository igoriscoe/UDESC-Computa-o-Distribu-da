package com.example.mqtt;

import org.eclipse.paho.client.mqttv3.*;
import org.eclipse.paho.client.mqttv3.persist.MemoryPersistence;

/**
 * Producer MQTT usando broker Adafruit.io
 * 
 * IMPORTANTE: Para usar este código, você precisa:
 * 1. Criar conta gratuita em https://io.adafruit.com/
 * 2. Obter seu USERNAME e AIO_KEY
 * 3. Criar um feed chamado "hello-world"
 * 4. Substituir as credenciais abaixo
 */
public class MQTTProducer {
    
    // Configurações do Adafruit.io
    private static final String BROKER = "ssl://io.adafruit.com:8883";
    private static final String USERNAME = "SEU_USERNAME_AQUI";  // Substituir pelo seu username
    private static final String AIO_KEY = "SUA_AIO_KEY_AQUI";   // Substituir pela sua AIO Key
    private static final String TOPIC = USERNAME + "/feeds/hello-world";
    private static final String CLIENT_ID = "JavaProducer_" + System.currentTimeMillis();
    
    public static void main(String[] args) {
        try {
            System.out.println("🚀 Iniciando MQTT Producer para Adafruit.io...");
            
            // Criar cliente MQTT
            MqttClient client = new MqttClient(BROKER, CLIENT_ID, new MemoryPersistence());
            
            // Configurar opções de conexão
            MqttConnectOptions options = new MqttConnectOptions();
            options.setUserName(USERNAME);
            options.setPassword(AIO_KEY.toCharArray());
            options.setCleanSession(true);
            options.setConnectionTimeout(10);
            options.setKeepAliveInterval(20);
            
            System.out.println("📡 Conectando ao broker Adafruit.io...");
            
            // Conectar ao broker
            client.connect(options);
            
            if (client.isConnected()) {
                System.out.println("✅ Conectado com sucesso!");
                
                // Preparar mensagem
                String message = "Olá, Igor Rismo Coelho!";
                MqttMessage mqttMessage = new MqttMessage(message.getBytes());
                mqttMessage.setQos(1); // QoS 1 (at least once delivery)
                mqttMessage.setRetained(false);
                
                System.out.println("📤 Enviando mensagem para o tópico: " + TOPIC);
                System.out.println("📝 Mensagem: " + message);
                
                // Publicar mensagem
                client.publish(TOPIC, mqttMessage);
                
                System.out.println("✅ Mensagem enviada com sucesso!");
                
                // Aguardar um pouco para garantir o envio
                Thread.sleep(2000);
                
            } else {
                System.err.println("❌ Falha na conexão!");
            }
            
            // Desconectar
            client.disconnect();
            System.out.println("🔌 Desconectado do broker.");
            
        } catch (MqttException e) {
            System.err.println("❌ Erro MQTT: " + e.getMessage());
            if (e.getCause() != null) {
                System.err.println("Causa: " + e.getCause().getMessage());
            }
        } catch (Exception e) {
            System.err.println("❌ Erro geral: " + e.getMessage());
            e.printStackTrace();
        }
    }
}