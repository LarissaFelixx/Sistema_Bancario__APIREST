package com.unifor.SistemaBancario.DTOs;

import com.unifor.SistemaBancario.Entidades.Cliente;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
@Getter @Setter
public class ClienteDTO {
    private Long id;
    private String nome;
    private String cpf;
    private String email;
    private LocalDate dataNascimento;
    private String endereco;
    private String telefone;
    private String senha;

    public ClienteDTO(Cliente cliente){
        id = cliente.getId();
        nome = cliente.getNome();
        cpf = cliente.getCpf();
        email = cliente.getEmail();
        dataNascimento = getDataNascimento();
        endereco = cliente.getEndereco();
        telefone = cliente.getTelefone();
        senha = cliente.getSenha();
    }


}
