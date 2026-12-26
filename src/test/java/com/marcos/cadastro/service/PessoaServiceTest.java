
package com.marcos.cadastro.service;

import com.marcos.cadastro.entity.Pessoa;
import com.marcos.cadastro.repository.PessoaRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PessoaServiceTest {

    @Mock
    private PessoaRepository pessoaRepository;

    @InjectMocks
    private PessoaService pessoaService;

    @Test
    void deveSalvarPessoa() {
        Pessoa pessoa = new Pessoa();

        when(pessoaRepository.save(pessoa)).thenReturn(pessoa);

        Pessoa resultado = pessoaService.salvar(pessoa);

        assertEquals(pessoa, resultado);
        verify(pessoaRepository).save(pessoa);
    }

    @Test
    void deveListarTodasAsPessoas() {
        List<Pessoa> listaPessoas = new ArrayList<>();
        Pessoa pessoa = new Pessoa();
        listaPessoas.add(pessoa);

        when(pessoaRepository.findAll()).thenReturn(listaPessoas);

        List<Pessoa> resultado = pessoaService.listarTodos();

        assertEquals(listaPessoas.size(), resultado.size());
        assertEquals(listaPessoas, resultado);

        verify(pessoaRepository).findAll();
    }

    @Test
    void deveBuscarPessoaPorId() {
        Integer id = 1;
        Pessoa pessoa = new Pessoa();

        Optional<Pessoa> pessoaOptional = Optional.of(pessoa);

        when(pessoaRepository.findById(id)).thenReturn(pessoaOptional);

        Optional<Pessoa> resultado = pessoaService.buscarPorId(id);

        assertTrue(resultado.isPresent());
        assertEquals(pessoa, resultado.get());

        verify(pessoaRepository).findById(id);
    }

    @Test
    void deveRetornarOptionalVazioQuandoPessoaNaoEncontrada() {
        Integer id = 50;

        when(pessoaRepository.findById(id)).thenReturn(Optional.empty());

        Optional<Pessoa> resultado = pessoaService.buscarPorId(id);

        assertTrue(resultado.isEmpty());

        verify(pessoaRepository).findById(id);
    }

    @Test
    void deveAtualizarPessoaQuandoEncontrada() {
        Integer id = 1;
        Pessoa pessoa = new Pessoa();
        Pessoa pessoaAtualizada = new Pessoa();

        Optional<Pessoa> pessoaEncontrada = Optional.of(pessoa);

        pessoaAtualizada.setNome("Marcos Atualizado");

        when(pessoaRepository.findById(id)).thenReturn(pessoaEncontrada);
        when(pessoaRepository.save(pessoa)).thenReturn(pessoa);

        Optional<Pessoa> resultado = pessoaService.atualizar(id, pessoaAtualizada);

        assertTrue(resultado.isPresent());
        assertEquals("Marcos Atualizado", resultado.get().getNome());

        verify(pessoaRepository).findById(id);
        verify(pessoaRepository).save(pessoa);
    }
    @Test
    void deveRetornarOptionalVazioQuandoPessoaNaoEncontradaAoAtualizar() {
        Integer id = 50;
        Pessoa pessoaAtualizada = new Pessoa();

        when(pessoaRepository.findById(id)).thenReturn(Optional.empty());

        Optional<Pessoa> resultado = pessoaService.atualizar(id, pessoaAtualizada);

        assertTrue(resultado.isEmpty());
        verify(pessoaRepository).findById(id);
        verify(pessoaRepository, never()).save(any(Pessoa.class));
    }

    @Test
    void deveDeletarPessoaQuandoEncontrada() {
        Integer id = 1;
        Pessoa pessoa = new Pessoa();

        when(pessoaRepository.findById(id)).thenReturn(Optional.of(pessoa));

        boolean resultado = pessoaService.deletar(id);

        assertTrue(resultado);
        verify(pessoaRepository).findById(id);
        verify(pessoaRepository).delete(pessoa);
    }

    @Test
    void naoDeveDeletarPessoaQuandoNaoEncontrada() {
        Integer id = 50;

        when(pessoaRepository.findById(id)).thenReturn(Optional.empty());

        boolean resultado = pessoaService.deletar(id);

        assertFalse(resultado);
        verify(pessoaRepository).findById(id);
        verify(pessoaRepository, never()).deleteById(anyInt());
    }
}
