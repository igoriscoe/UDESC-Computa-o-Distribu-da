package com.example.mqtt;

import org.eclipse.paho.client.mqttv3.*;
import org.eclipse.paho.client.mqttv3.persist.MemoryPersistence;

/**
 * Consumer MQTT usando broker Adafruit.io
 * 
 * IMPORTANTE: Para usar este código, você precisa:
 * 1. Criar conta gratuita em https://io.adafruit.com/
 * 2. Obter seu USERNAME e AIO_KEY
 * 3. Criar um feed chamado "hello-world"
 * 4. Substituir as credenciais abaixo
 */
public class MQTTConsumer {
    
    // Configurações do Adafruit.io
    private static final String BROKER = "ssl://io.adafruit.com:8883";
    private static final String USERNAME = "SEU_USERNAME_AQUI";  // Substituir pelo seu username
    private static final String AIO_KEY = "SUA_AIO_KEY_AQUI";   // Substituir pela sua AIO Key
    private static final String TOPIC = USERNAME + "/feeds/hello-world";
    private static final String CLIENT_ID = "JavaConsumer_" + System.currentTimeMillis();
    
    public static void main(String[] args) {
        try {
            System.out.println("🚀 Iniciando MQTT Consumer para Adafruit.io...");
            
            // Criar cliente MQTT
            MqttClient client = new MqttClient(BROKER, CLIENT_ID, new MemoryPersistence());
            
            // Configurar callback para receber mensagens
            client.setCallback(new MqttCallback() {
                @Override
                public void connectionLost(Throwable cause) {
                    System.err.println("❌ Conexão perdida: " + cause.getMessage());
                }
                
                @Override
                public void messageArrived(String topic, MqttMessage message) throws Exception {
                    String receivedMessage = new String(message.getPayload());
                    System.out.println("\n🎉 MENSAGEM RECEBIDA!");
                    System.out.println("📍 Tópico: " + topic);
                    System.out.println("📝 Mensagem: " + receivedMessage);
                    System.out.println("🔢 QoS: " + message.getQos());
                    System.out.println("🕒 Timestamp: " + new java.util.Date());
                    System.out.println("----------------------------------------");
                }
                
                @Override
                public void deliveryComplete(IMqttDeliveryToken token) {
                    // Não usado para consumer
                }
            });
            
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
                
                // Subscribir ao tópico
                System.out.println("📥 Subscrevendo ao tópico: " + TOPIC);
                client.subscribe(TOPIC, 1); // QoS 1
                
                System.out.println("👂 Aguardando mensagens... (Pressione CTRL+C para sair)");
                
                // Manter o consumer rodando
                while (true) {
                    Thread.sleep(1000);
                }
                
            } else {
                System.err.println("❌ Falha na conexão!");
            }
            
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