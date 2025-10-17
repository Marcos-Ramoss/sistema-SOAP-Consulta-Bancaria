package com.consultarconta.dominio.entidades;

import com.consultarconta.dominio.enums.TipoConta;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Conta {
    
    private String numeroConta;
    private String titular;
    private BigDecimal saldo;
    private TipoConta tipoConta;
    private String agencia;
}
