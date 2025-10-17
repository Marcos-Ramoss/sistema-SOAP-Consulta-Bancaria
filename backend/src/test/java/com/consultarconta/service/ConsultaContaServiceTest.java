package com.consultarconta.service;

import com.consultarconta.dominio.entidades.Conta;
import com.consultarconta.dominio.enums.TipoConta;
import com.consultarconta.exceptions.ContaNaoEncontradaExcecao;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class ConsultaContaServiceTest {

    @InjectMocks
    private ConsultaContaService consultaContaService;

    @Test
    void deveConsultarContaExistente() {
        // Given
        String numeroConta = "12345-6";

        // When
        Conta resultado = consultaContaService.consultarPorNumero(numeroConta);

        // Then
        assertNotNull(resultado);
        assertEquals("12345-6", resultado.getNumeroConta());
        assertEquals("João Silva", resultado.getTitular());
        assertEquals(new BigDecimal("1500.00"), resultado.getSaldo());
        assertEquals(TipoConta.CORRENTE, resultado.getTipoConta());
        assertEquals("001", resultado.getAgencia());
    }

    @Test
    void deveLancarExcecaoQuandoContaNaoExiste() {
        // Given
        String numeroContaInexistente = "99999-9";

        // When & Then
        ContaNaoEncontradaExcecao excecao = assertThrows(
                ContaNaoEncontradaExcecao.class,
                () -> consultaContaService.consultarPorNumero(numeroContaInexistente)
        );

        assertEquals("Conta não encontrada: 99999-9", excecao.getMessage());
    }

    @Test
    void deveConsultarContaPoupanca() {
        // Given
        String numeroConta = "67890-1";

        // When
        Conta resultado = consultaContaService.consultarPorNumero(numeroConta);

        // Then
        assertNotNull(resultado);
        assertEquals("67890-1", resultado.getNumeroConta());
        assertEquals("Maria Santos", resultado.getTitular());
        assertEquals(TipoConta.POUPANCA, resultado.getTipoConta());
    }

    @Test
    void deveConsultarContaSalario() {
        // Given
        String numeroConta = "11111-2";

        // When
        Conta resultado = consultaContaService.consultarPorNumero(numeroConta);

        // Then
        assertNotNull(resultado);
        assertEquals("11111-2", resultado.getNumeroConta());
        assertEquals("Pedro Oliveira", resultado.getTitular());
        assertEquals(TipoConta.SALARIO, resultado.getTipoConta());
    }
}
