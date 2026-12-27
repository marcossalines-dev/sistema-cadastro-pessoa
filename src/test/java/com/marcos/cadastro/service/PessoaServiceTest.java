package com.marcos.cadastro.service;

import com.marcos.cadastro.dto.PessoaRequest;
import com.marcos.cadastro.entity.Pessoa;
import com.marcos.cadastro.entity.Status;
import com.marcos.cadastro.repository.PessoaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;
import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PessoaServiceTest {
    @Mock PessoaRepository repository;
    PessoaService service;

    @BeforeEach
    void preparar() {
        service = new PessoaService(repository, new RiscoService(repository));
    }

    private Pessoa cadastrar(String cpf, String email) {
        when(repository.save(any(Pessoa.class))).thenAnswer(i -> i.getArgument(0));
        return service.salvar(new PessoaRequest("Ana Teste", cpf, email, "51999999999",
                LocalDate.of(2000, 1, 1), "Brasileira"));
    }

    @Test
    void aprovaCadastroSemRisco() {
        assertEquals(Status.APROVADO, cadastrar("52998224725", "ana@exemplo.com").getStatus());
    }

    @Test
    void reprovaCpfInvalido() {
        assertEquals(Status.REPROVADO, cadastrar("11111111111", "ana@exemplo.com").getStatus());
    }

    @Test
    void enviaEmailDescartavelParaAnalise() {
        assertEquals(Status.EM_ANALISE, cadastrar("52998224725", "ana@yopmail.com").getStatus());
    }

    @Test
    void reprovaCpfDuplicado() {
        when(repository.countByCpfAndIdNot("52998224725", -1)).thenReturn(1L);
        assertEquals(Status.REPROVADO, cadastrar("52998224725", "ana@exemplo.com").getStatus());
    }

    @Test
    void lancaErroQuandoNaoEncontra() {
        when(repository.findById(50)).thenReturn(Optional.empty());
        assertThrows(ResponseStatusException.class, () -> service.buscar(50));
    }
}
