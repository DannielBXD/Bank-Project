package com.example.dto;

import com.example.model.Conta;

public record DadosListagemConta(String nomeCliente, String numeroConta, String numeroAgencia, String tipoConta) {
    public DadosListagemConta(Conta conta) {
        this(conta.getNumeroConta(), conta.getNumeroAgencia(), conta.getTipoConta(), conta.getNomeCliente());
    }
}
