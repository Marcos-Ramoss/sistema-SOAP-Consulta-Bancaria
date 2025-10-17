package com.consultarconta.service;

import com.consultarconta.dominio.entidades.Conta;
import com.consultarconta.dominio.enums.TipoConta;
import com.consultarconta.exceptions.ContaNaoEncontradaExcecao;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

@Service
@Slf4j
public class ConsultaContaService {

    // Dados mockados para demonstração
    private final Map<String, Conta> contasMockadas = inicializarContasMockadas();

    public Conta consultarPorNumero(String numeroConta) {
        log.info("Consultando conta: {}", numeroConta);
        
        Conta conta = contasMockadas.get(numeroConta);
        
        if (conta == null) {
            log.warn("Conta não encontrada: {}", numeroConta);
            throw new ContaNaoEncontradaExcecao("Conta não encontrada: " + numeroConta);
        }
        
        log.info("Conta encontrada: {} - {}", conta.getNumeroConta(), conta.getTitular());
        return conta;
    }

    private Map<String, Conta> inicializarContasMockadas() {
        Map<String, Conta> contas = new HashMap<>();
        
        contas.put("12345-6", Conta.builder()
                .numeroConta("12345-6")
                .titular("João Silva")
                .saldo(new BigDecimal("1500.00"))
                .tipoConta(TipoConta.CORRENTE)
                .agencia("001")
                .build());
                
        contas.put("67890-1", Conta.builder()
                .numeroConta("67890-1")
                .titular("Maria Santos")
                .saldo(new BigDecimal("2500.50"))
                .tipoConta(TipoConta.POUPANCA)
                .agencia("002")
                .build());
                
        contas.put("11111-2", Conta.builder()
                .numeroConta("11111-2")
                .titular("Pedro Oliveira")
                .saldo(new BigDecimal("3200.75"))
                .tipoConta(TipoConta.SALARIO)
                .agencia("001")
                .build());
                
        contas.put("22222-3", Conta.builder()
                .numeroConta("22222-3")
                .titular("Ana Costa")
                .saldo(new BigDecimal("800.25"))
                .tipoConta(TipoConta.CORRENTE)
                .agencia("003")
                .build());
                
        contas.put("33333-4", Conta.builder()
                .numeroConta("33333-4")
                .titular("Carlos Ferreira")
                .saldo(new BigDecimal("5000.00"))
                .tipoConta(TipoConta.POUPANCA)
                .agencia("002")
                .build());
        
        return contas;
    }
}
