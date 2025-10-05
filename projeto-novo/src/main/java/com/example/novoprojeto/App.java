package com.example.novoprojeto;

/**
 * Classe principal do novo projeto Maven
 */
public class App {
    
    public static void main(String[] args) {
        System.out.println("🚀 Bem-vindo ao Novo Projeto Maven!");
        
        Servico servico = new Servico();
        String resultado = servico.processar("Olá do novo projeto!");
        System.out.println("Resultado: " + resultado);
    }
}