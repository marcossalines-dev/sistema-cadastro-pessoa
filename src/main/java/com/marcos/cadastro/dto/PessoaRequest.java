package com.marcos.cadastro.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public record PessoaRequest(
        @NotBlank @Size(max = 100) String nome,
        @NotNull @Pattern(regexp = "\\d{11}", message = "CPF deve ter 11 números") String cpf,
        @NotBlank @Email @Size(max = 150) String email,
        @NotNull @Pattern(regexp = "\\d{10,11}", message = "Telefone com DDD, só números") String telefone,
        @NotNull @Past LocalDate dataNascimento,
        @NotBlank @Size(max = 50) String nacionalidade) {
}
