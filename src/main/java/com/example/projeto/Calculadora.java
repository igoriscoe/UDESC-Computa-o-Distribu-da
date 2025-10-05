package com.example.projeto;

/**
 * Classe utilitária para operações matemáticas básicas
 */
public class Calculadora {
    
    /**
     * Soma dois números inteiros
     * @param a primeiro número
     * @param b segundo número
     * @return a soma de a e b
     */
    public int somar(int a, int b) {
        return a + b;
    }
    
    /**
     * Subtrai dois números inteiros
     * @param a primeiro número
     * @param b segundo número
     * @return a subtração de a e b
     */
    public int subtrair(int a, int b) {
        return a - b;
    }
    
    /**
     * Multiplica dois números inteiros
     * @param a primeiro número
     * @param b segundo número
     * @return a multiplicação de a e b
     */
    public int multiplicar(int a, int b) {
        return a * b;
    }
    
    /**
     * Divide dois números inteiros
     * @param a dividendo
     * @param b divisor
     * @return a divisão de a por b
     * @throws IllegalArgumentException se b for zero
     */
    public double dividir(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Divisão por zero não é permitida");
        }
        return (double) a / b;
    }
}