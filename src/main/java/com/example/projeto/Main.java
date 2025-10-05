package com.example.projeto;

/**
 * Classe principal do projeto de Computação Distribuída
 */
public class Main {
    
    public static void main(String[] args) {
        System.out.println("Bem-vindo ao Projeto de Computação Distribuída!");
        
        Calculadora calc = new Calculadora();
        int resultado = calc.somar(5, 3);
        System.out.println("5 + 3 = " + resultado);
    }
}