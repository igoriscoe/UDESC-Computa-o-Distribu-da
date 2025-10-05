package com.example.novoprojeto;

/**
 * Classe de serviço para demonstrar funcionalidades
 */
public class Servico {
    
    /**
     * Processa uma mensagem
     * @param mensagem a mensagem a ser processada
     * @return a mensagem processada
     */
    public String processar(String mensagem) {
        if (mensagem == null || mensagem.trim().isEmpty()) {
            return "Mensagem vazia!";
        }
        
        return "Processado: " + mensagem.toUpperCase();
    }
    
    /**
     * Calcula o comprimento de uma string
     * @param texto o texto para calcular o comprimento
     * @return o comprimento do texto
     */
    public int calcularComprimento(String texto) {
        return texto != null ? texto.length() : 0;
    }
    
    /**
     * Inverte uma string
     * @param texto o texto a ser invertido
     * @return o texto invertido
     */
    public String inverter(String texto) {
        if (texto == null) {
            return null;
        }
        
        return new StringBuilder(texto).reverse().toString();
    }
}