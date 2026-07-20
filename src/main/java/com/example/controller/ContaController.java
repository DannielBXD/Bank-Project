package com.example.controller;

import com.example.dto.ContaDTO;
import com.example.dto.DadosListagemConta;
import com.example.model.Conta;
import com.example.repository.ContaRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("contas")
public class ContaController {

    @Autowired
    private ContaRepository repository;

    @PostMapping
    public void CadastroConta(@RequestBody @Valid ContaDTO dados) {
        repository.save(new Conta(dados));

    }

    @GetMapping
    public List<DadosListagemConta> listarContas() {
        return repository.findAll().stream().map(DadosListagemConta::new).toList();
    }


}
