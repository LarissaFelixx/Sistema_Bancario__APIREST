package com.unifor.SistemaBancario.Servicos;

import com.unifor.SistemaBancario.DTOs.ClienteDTO;
import com.unifor.SistemaBancario.Entidades.Cliente;
import com.unifor.SistemaBancario.Repositorios.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ClienteService {
    @Autowired
    private ClienteRepository clienteRepository;

    public ClienteDTO criarCliente(Cliente cliente){
        cliente = clienteRepository.save(cliente);
        return new ClienteDTO(cliente);
    }

    public List<ClienteDTO> listarClientes(){
        List<Cliente> clientes = clienteRepository.findAll();
        List<ClienteDTO> clienteDTOS = new ArrayList<>();

        clientes.forEach(cliente -> {
            ClienteDTO clienteDTO = new ClienteDTO(cliente);
            clienteDTOS.add(clienteDTO);
        });
        return clienteDTOS;
    }

    public ClienteDTO buscarPorId(Long id){
       Optional<Cliente> clienteOPT = clienteRepository.findById(id);
       if (clienteOPT.isEmpty()){
           throw new RuntimeException("Cliente não encontrado para o id: " + id);
       }
       Cliente cliente = clienteOPT.get();
       return  new ClienteDTO(cliente);
    }

    public ClienteDTO atualizarCliente(Long id, Cliente cliente){
        Optional<Cliente> clienteOPT = clienteRepository.findById(id);
        if (clienteOPT.isEmpty()){
            throw new RuntimeException("Cliente não encontrado para o id: " + id);
        }
        Cliente clienteParaAtualizar = clienteOPT.get();
        clienteParaAtualizar.setNome(cliente.getNome());
        clienteParaAtualizar.setCpf(cliente.getCpf());
        clienteParaAtualizar.setEmail(cliente.getEmail());
        clienteParaAtualizar.setDataNascimento(cliente.getDataNascimento());
        clienteParaAtualizar.setEndereco(cliente.getEndereco());
        clienteParaAtualizar.setSenha(cliente.getSenha());
        clienteParaAtualizar.setTelefone(cliente.getTelefone());
        clienteRepository.save(clienteParaAtualizar);
        return new ClienteDTO(clienteParaAtualizar);
    }

    public void excluirCliente(Long id){
        clienteRepository.deleteById(id);
    }

}
