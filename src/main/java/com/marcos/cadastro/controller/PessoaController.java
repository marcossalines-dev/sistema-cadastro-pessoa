package com.marcos.cadastro.controller;

import com.marcos.cadastro.dto.PessoaRequest;
import com.marcos.cadastro.dto.PessoaResponse;
import com.marcos.cadastro.entity.Status;
import com.marcos.cadastro.service.PessoaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/pessoas")
public class PessoaController {
    private final PessoaService service;

    public PessoaController(PessoaService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PessoaResponse salvar(@Valid @RequestBody PessoaRequest dados) {
        return PessoaResponse.de(service.salvar(dados));
    }

    @GetMapping
    public List<PessoaResponse> listar(@RequestParam(name = "status", required = false) Status status,
                                       @RequestParam(name = "pagina", defaultValue = "0") int pagina) {
        return service.listar(status, Math.max(pagina, 0)).stream().map(PessoaResponse::de).toList();
    }

    @GetMapping("/{id}")
    public PessoaResponse buscar(@PathVariable("id") Integer id) {
        return PessoaResponse.de(service.buscar(id));
    }

    @PutMapping("/{id}")
    public PessoaResponse atualizar(@PathVariable("id") Integer id, @Valid @RequestBody PessoaRequest dados) {
        return PessoaResponse.de(service.atualizar(id, dados));
    }

    @PatchMapping("/{id}/decisao")
    public PessoaResponse decidir(@PathVariable("id") Integer id, @RequestParam("status") Status status) {
        return PessoaResponse.de(service.decidir(id, status));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable("id") Integer id) {
        service.deletar(id);
    }
}
