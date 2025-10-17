package com.consultarconta.controller;

import com.consultarconta.dominio.entidades.Conta;
import com.consultarconta.service.ConsultaContaService;

import jakarta.xml.bind.JAXBElement;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import javax.xml.namespace.QName;

@Endpoint
@RequiredArgsConstructor
@Slf4j
public class ConsultaContaController {

    private static final String NAMESPACE_URI = "http://consultarconta.com/soap";
    private final ConsultaContaService consultaContaService;

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "ConsultarContaRequest")
    @ResponsePayload
    public JAXBElement<Conta> consultarConta(@RequestPayload Element request) {
        
        // Extrair o número da conta do XML
        NodeList numeroContaNodes = request.getElementsByTagNameNS(null, "numeroConta");
        String numeroConta = "";
        if (numeroContaNodes.getLength() > 0) {
            numeroConta = numeroContaNodes.item(0).getTextContent();
        }
        
        log.info("Recebida requisição SOAP para consulta de conta: {}", numeroConta);
        
        Conta conta = consultaContaService.consultarPorNumero(numeroConta);
        
        log.info("Retornando dados da conta: {}", conta.getNumeroConta());
        
        return new JAXBElement<>(new QName(NAMESPACE_URI, "conta"), Conta.class, conta);
    }
}
