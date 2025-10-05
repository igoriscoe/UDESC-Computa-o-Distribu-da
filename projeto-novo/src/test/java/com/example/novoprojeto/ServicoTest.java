package com.example.novoprojeto;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes unitários para a classe Servico
 */
@DisplayName("Testes do Serviço")
public class ServicoTest {
    
    private Servico servico;
    
    @BeforeEach
    void setUp() {
        servico = new Servico();
    }
    
    @Test
    @DisplayName("Deve processar mensagem corretamente")
    void testProcessar() {
        // Arrange
        String mensagem = "hello world";
        String esperado = "Processado: HELLO WORLD";
        
        // Act
        String resultado = servico.processar(mensagem);
        
        // Assert
        assertEquals(esperado, resultado);
    }
    
    @Test
    @DisplayName("Deve retornar mensagem vazia para null")
    void testProcessarComNull() {
        // Act
        String resultado = servico.processar(null);
        
        // Assert
        assertEquals("Mensagem vazia!", resultado);
    }
    
    @Test
    @DisplayName("Deve calcular comprimento corretamente")
    void testCalcularComprimento() {
        // Arrange
        String texto = "Java Maven";
        
        // Act
        int resultado = servico.calcularComprimento(texto);
        
        // Assert
        assertEquals(10, resultado);
    }
    
    @Test
    @DisplayName("Deve inverter string corretamente")
    void testInverter() {
        // Arrange
        String texto = "abc";
        String esperado = "cba";
        
        // Act
        String resultado = servico.inverter(texto);
        
        // Assert
        assertEquals(esperado, resultado);
    }
    
    @Test
    @DisplayName("Deve retornar null para string null")
    void testInverterComNull() {
        // Act
        String resultado = servico.inverter(null);
        
        // Assert
        assertNull(resultado);
    }
}