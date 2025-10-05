# Projeto MQTT com Adafruit.io

Este projeto demonstra um "Hello World" usando MQTT com o broker gratuito Adafruit.io.

## 🔧 **Configuração do Adafruit.io**

### 1. **Criar conta gratuita:**
   - Acesse: https://io.adafruit.com/
   - Clique em "Get started for free"
   - Crie sua conta

### 2. **Obter credenciais:**
   - Faça login no Adafruit.io
   - Clique no ícone de chave 🔑 (AIO Key) no topo da página
   - Anote seu **USERNAME** e **AIO KEY**

### 3. **Criar Feed:**
   - No dashboard, clique em "Feeds"
   - Clique em "Create a New Feed"
   - Nome: `hello-world`
   - Clique em "Create"

### 4. **Configurar o código:**
   
**Em `MQTTProducer.java` e `MQTTConsumer.java`, substitua:**
```java
private static final String USERNAME = "SEU_USERNAME_AQUI";  // Seu username
private static final String AIO_KEY = "SUA_AIO_KEY_AQUI";   // Sua AIO Key
```

## 🚀 **Como executar:**

### 1. **Compilar:**
```bash
cd projeto-mqtt
mvn compile
```

### 2. **Executar Consumer (Terminal 1):**
```bash
mvn exec:java -Dexec.mainClass="com.example.mqtt.MQTTConsumer"
```

### 3. **Executar Producer (Terminal 2):**
```bash
mvn exec:java -Dexec.mainClass="com.example.mqtt.MQTTProducer"
```

## 📱 **Monitoramento no Adafruit.io:**

1. Acesse seu dashboard em https://io.adafruit.com/
2. Clique no feed "hello-world"
3. Veja as mensagens chegando em tempo real!

## 🔍 **O que você verá:**

### **Producer Output:**
```
🚀 Iniciando MQTT Producer para Adafruit.io...
📡 Conectando ao broker Adafruit.io...
✅ Conectado com sucesso!
📤 Enviando mensagem para o tópico: username/feeds/hello-world
📝 Mensagem: Olá, Igor Rismo Coelho!
✅ Mensagem enviada com sucesso!
🔌 Desconectado do broker.
```

### **Consumer Output:**
```
🚀 Iniciando MQTT Consumer para Adafruit.io...
📡 Conectando ao broker Adafruit.io...
✅ Conectado com sucesso!
📥 Subscrevendo ao tópico: username/feeds/hello-world
👂 Aguardando mensagens...

🎉 MENSAGEM RECEBIDA!
📍 Tópico: username/feeds/hello-world
📝 Mensagem: Olá, Igor Rismo Coelho!
🔢 QoS: 1
🕒 Timestamp: Fri Oct 04 22:45:00 BRT 2025
```

## ⚡ **Recursos do Adafruit.io:**

- ✅ **Gratuito** (até 30 mensagens/minuto)
- ✅ **Dashboard visual** em tempo real
- ✅ **SSL/TLS** nativo (porta 8883)
- ✅ **Histórico** de mensagens
- ✅ **Widgets** para visualização
- ✅ **API REST** adicional

## 🔄 **Diferenças MQTT vs AMQP:**

| Aspecto | AMQP (RabbitMQ) | MQTT (Adafruit.io) |
|---------|-----------------|-------------------|
| **Complexidade** | Alta | **Simples** |
| **Overhead** | Alto | **Baixo** |
| **Tópicos** | Exchanges/Queues | **Topics simples** |
| **QoS** | Acknowledgments | **0, 1, 2** |
| **Uso típico** | Enterprise | **IoT, sensores** |

## 🎯 **Próximos passos:**

1. Configure suas credenciais
2. Execute o teste
3. Monitore no dashboard do Adafruit.io
4. Tire prints dos resultados! 📸