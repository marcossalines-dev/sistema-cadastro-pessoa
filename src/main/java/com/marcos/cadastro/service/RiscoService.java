package com.marcos.cadastro.service;

import com.marcos.cadastro.entity.Pessoa;
import com.marcos.cadastro.entity.Status;
import com.marcos.cadastro.repository.PessoaRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Service
public class RiscoService {
    private static final Set<String> DESCARTAVEIS = Set.of("mailinator.com", "yopmail.com", "10minutemail.com");
    private final PessoaRepository repository;

    public RiscoService(PessoaRepository repository) {
        this.repository = repository;
    }

    public void avaliar(Pessoa p) {
        Integer id = p.getId() == null ? -1 : p.getId();
        List<String> motivos = new ArrayList<>();
        int score = 0;

        if (!cpfValido(p.getCpf())) { score += 100; motivos.add("CPF inválido"); }
        if (repository.countByCpfAndIdNot(p.getCpf(), id) > 0) { score += 80; motivos.add("CPF já cadastrado"); }
        String dominio = p.getEmail().substring(p.getEmail().indexOf('@') + 1).toLowerCase();
        if (DESCARTAVEIS.contains(dominio)) { score += 40; motivos.add("E-mail descartável"); }
        if (repository.countByTelefoneAndIdNot(p.getTelefone(), id) >= 2) { score += 30; motivos.add("Telefone repetido"); }
        if (p.getId() == null && repository.countByEmailAndCriadoEmAfter(p.getEmail(), LocalDateTime.now().minusMinutes(10)) >= 2) {
            score += 30; motivos.add("Muitas tentativas em 10 minutos");
        }
        if (p.getDataNascimento().isAfter(LocalDate.now().minusYears(18))) { score += 30; motivos.add("Menor de 18 anos"); }

        p.setScore(score);
        p.setStatus(score >= 70 ? Status.REPROVADO : score >= 30 ? Status.EM_ANALISE : Status.APROVADO);
        p.setMotivos(String.join("; ", motivos));
    }

    static boolean cpfValido(String cpf) {
        if (cpf.chars().distinct().count() == 1) return false;
        return digito(cpf, 9) == cpf.charAt(9) - '0' && digito(cpf, 10) == cpf.charAt(10) - '0';
    }

    private static int digito(String cpf, int tamanho) {
        int soma = 0;
        for (int i = 0; i < tamanho; i++) soma += (cpf.charAt(i) - '0') * (tamanho + 1 - i);
        int resto = soma * 10 % 11;
        return resto == 10 ? 0 : resto;
    }
}
