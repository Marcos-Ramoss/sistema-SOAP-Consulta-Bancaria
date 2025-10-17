package com.consultarconta.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.consultarconta.dominio.entidades.Conta;
import com.consultarconta.dominio.enums.TipoConta;
import com.consultarconta.service.ConsultaContaService;

import jakarta.xml.bind.JAXBElement;

@ExtendWith(MockitoExtension.class)
class ConsultaContaControllerTest {

    @Mock
    private ConsultaContaService consultaContaService;

    @InjectMocks
    private ConsultaContaController consultaContaController;

    private Conta conta;

    @BeforeEach
    void setUp() {
        conta = Conta.builder()
                .numeroConta("12345-6")
                .titular("João Silva")
                .saldo(new BigDecimal("1500.00"))
                .tipoConta(TipoConta.CORRENTE)
                .agencia("001")
                .build();
    }

    @Test
    void deveConsultarContaComSucesso() throws Exception {
        // Given
        String numeroConta = "12345-6";
        
        // Criar um Element mock para simular o XML
        org.w3c.dom.Document document = javax.xml.parsers.DocumentBuilderFactory.newInstance().newDocumentBuilder().newDocument();
        org.w3c.dom.Element requestElement = document.createElementNS("http://consultarconta.com/soap", "ConsultarContaRequest");
        org.w3c.dom.Element numeroContaElement = document.createElementNS("http://consultarconta.com/soap", "numeroConta");
        numeroContaElement.setTextContent(numeroConta);
        requestElement.appendChild(numeroContaElement);
        
        when(consultaContaService.consultarPorNumero(numeroConta)).thenReturn(conta);

        // When
        JAXBElement<Conta> response = consultaContaController.consultarConta(requestElement);

        // Then
        assertNotNull(response);
        assertNotNull(response.getValue());
        assertEquals("12345-6", response.getValue().getNumeroConta());
        assertEquals("João Silva", response.getValue().getTitular());
        assertEquals(new BigDecimal("1500.00"), response.getValue().getSaldo());
        assertEquals(TipoConta.CORRENTE, response.getValue().getTipoConta());
        assertEquals("001", response.getValue().getAgencia());
    }
}
