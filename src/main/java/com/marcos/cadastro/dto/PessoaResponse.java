package com.marcos.cadastro.dto;

import com.marcos.cadastro.entity.Pessoa;
import com.marcos.cadastro.entity.Status;

public record PessoaResponse(Integer id, String nome, String cpf, int score, Status status, String motivos) {
    public static PessoaResponse de(Pessoa p) {
        // CPF mascarado: não exponha dado pessoal sem necessidade
        String cpf = "***." + p.getCpf().substring(3, 6) + ".***-**";
        return new PessoaResponse(p.getId(), p.getNome(), cpf, p.getScore(), p.getStatus(), p.getMotivos());
    }
}
