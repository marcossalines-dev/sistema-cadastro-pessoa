package com.marcos.cadastro.service;

import com.marcos.cadastro.dto.PessoaRequest;
import com.marcos.cadastro.entity.Pessoa;
import com.marcos.cadastro.entity.Status;
import com.marcos.cadastro.repository.PessoaRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
public class PessoaService {
    private final PessoaRepository repository;
    private final RiscoService risco;

    public PessoaService(PessoaRepository repository, RiscoService risco) {
        this.repository = repository;
        this.risco = risco;
    }

    public Pessoa salvar(PessoaRequest dados) {
        return avaliarESalvar(new Pessoa(), dados);
    }

    public List<Pessoa> listar(Status status, int pagina) {
        var page = PageRequest.of(pagina, 20, Sort.by("id"));
        return (status == null ? repository.findAll(page) : repository.findByStatus(status, page)).getContent();
    }

    public Pessoa buscar(Integer id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Cadastro não encontrado"));
    }

    @Transactional
    public Pessoa atualizar(Integer id, PessoaRequest dados) {
        return avaliarESalvar(buscar(id), dados);
    }

    @Transactional
    public Pessoa decidir(Integer id, Status decisao) {
        Pessoa p = buscar(id);
        if (p.getStatus() != Status.EM_ANALISE || decisao == Status.EM_ANALISE) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Só é possível aprovar ou reprovar cadastro em análise");
        }
        p.setStatus(decisao);
        return repository.save(p);
    }

    public void deletar(Integer id) {
        repository.delete(buscar(id));
    }

    private Pessoa avaliarESalvar(Pessoa p, PessoaRequest d) {
        p.setNome(d.nome());
        p.setCpf(d.cpf());
        p.setEmail(d.email().toLowerCase());
        p.setTelefone(d.telefone());
        p.setDataNascimento(d.dataNascimento());
        p.setNacionalidade(d.nacionalidade());
        risco.avaliar(p);
        return repository.save(p);
    }
}
