package com.example.model;

import com.example.dto.ContaDTO;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity(name = "Conta")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Conta {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String numeroAgencia;
    private String numeroConta;
    private double saldo;
    private String nomeCliente;
    private String tipoConta;


    public Conta(ContaDTO dados) {
        this.numeroAgencia = dados.numeroAgencia();
        this.numeroConta = dados.numeroConta();
        this.saldo = dados.saldo();
        this.nomeCliente = dados.nomeCliente();
        this.tipoConta = dados.tipoConta();
    }

    public String getNumeroAgencia() {
        return numeroAgencia;
    }

    public String getNumeroConta() {
        return numeroConta;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public String getTipoConta() {
        return tipoConta;
    }
}
