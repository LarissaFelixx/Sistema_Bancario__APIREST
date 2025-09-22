package com.unifor.SistemaBancario.Controller;

import com.unifor.SistemaBancario.DTOs.ClienteDTO;
import com.unifor.SistemaBancario.Entidades.Cliente;
import com.unifor.SistemaBancario.Servicos.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("clientes")
public class ClienteController {
    @Autowired
    private ClienteService clienteService;

    @PostMapping
    public ClienteDTO criarCliente(@RequestBody Cliente cliente){
        return clienteService.criarCliente(cliente);
    }

    @GetMapping
    public List<ClienteDTO> listarClientes(){
        return clienteService.listarClientes();
    }

    @GetMapping("{id}")
    public  ClienteDTO buscarPorId(@PathVariable Long id){
        return clienteService.buscarPorId(id);
    }

    @PutMapping("{id}")
    public ClienteDTO atualizarCliente(@PathVariable Long id, @RequestBody Cliente cliente){
        return  clienteService.atualizarCliente(id, cliente);
    }

    @DeleteMapping("{id}")
    public void excluirCliente(@PathVariable Long id){
        clienteService.excluirCliente(id);
    }
}
