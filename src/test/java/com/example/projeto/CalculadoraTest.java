package com.example.projeto;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes unitários para a classe Calculadora
 */
@DisplayName("Testes da Calculadora")
public class CalculadoraTest {
    
    private Calculadora calculadora;
    
    @BeforeEach
    void setUp() {
        calculadora = new Calculadora();
    }
    
    @Test
    @DisplayName("Deve somar dois números corretamente")
    void testSomar() {
        // Arrange
        int a = 5;
        int b = 3;
        int esperado = 8;
        
        // Act
        int resultado = calculadora.somar(a, b);
        
        // Assert
        assertEquals(esperado, resultado, "5 + 3 deve ser igual a 8");
    }
    
    @Test
    @DisplayName("Deve subtrair dois números corretamente")
    void testSubtrair() {
        // Arrange
        int a = 10;
        int b = 4;
        int esperado = 6;
        
        // Act
        int resultado = calculadora.subtrair(a, b);
        
        // Assert
        assertEquals(esperado, resultado, "10 - 4 deve ser igual a 6");
    }
    
    @Test
    @DisplayName("Deve multiplicar dois números corretamente")
    void testMultiplicar() {
        // Arrange
        int a = 6;
        int b = 7;
        int esperado = 42;
        
        // Act
        int resultado = calculadora.multiplicar(a, b);
        
        // Assert
        assertEquals(esperado, resultado, "6 * 7 deve ser igual a 42");
    }
    
    @Test
    @DisplayName("Deve dividir dois números corretamente")
    void testDividir() {
        // Arrange
        int a = 15;
        int b = 3;
        double esperado = 5.0;
        
        // Act
        double resultado = calculadora.dividir(a, b);
        
        // Assert
        assertEquals(esperado, resultado, 0.001, "15 / 3 deve ser igual a 5.0");
    }
    
    @Test
    @DisplayName("Deve lançar exceção ao dividir por zero")
    void testDividirPorZero() {
        // Arrange
        int a = 10;
        int b = 0;
        
        // Act & Assert
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class, 
            () -> calculadora.dividir(a, b),
            "Divisão por zero deve lançar IllegalArgumentException"
        );
        
        assertEquals("Divisão por zero não é permitida", exception.getMessage());
    }
}