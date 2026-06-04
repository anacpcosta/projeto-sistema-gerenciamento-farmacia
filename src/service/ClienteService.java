package service;

import entities.Cliente;
import java.util.ArrayList;

public class ClienteService {
    private ArrayList<Cliente> clientes = new ArrayList<>();

    public void cadastrarCliente(Cliente cliente) {
        clientes.add(cliente);
        System.out.println("\n>> CLIENTE CADASTRADO COM SUCESSO!<<\n");
        System.out.println(cliente);
    }

    public void listarClientes() {
        System.out.println("====== LISTA DE CLIENTES ======");
        for (Cliente cliente : clientes) {
            System.out.println(cliente);
            System.out.println("-----------------------------");

        }
        System.out.println("===============================");
    }

    public void atualizarCliente(String cpf, String telefone, String endereco) {
        for (Cliente cliente: clientes) {
            if (cliente.getCpf().equals(cpf)) {
                cliente.setTelefone(telefone);
                System.out.println("Telefone atualizado: " + cliente.getTelefone());
                cliente.setEndereco(endereco);
                System.out.println("Endereço atualizado: " + cliente.getEndereco());
                return;
            }
        }
        System.out.println("\n>> CLIENTE NÃO ENCONTRADO! <<\n");
    }

    public void deletarCliente(String cpf) {
        for (Cliente cliente: clientes) {
            if (cliente.getCpf().equals(cpf)) {
                clientes.remove(cliente);
                System.out.println("Cliente removido: " + cliente.getCpf());
                return;
            }
        }
        System.out.println("\n>> CLIENTE NÃO ENCONTRADO! <<\n");
    }

    public Cliente buscaPorCpf(String cpf) {
        for (Cliente cliente: clientes) {
            if (cliente.getCpf().equals(cpf)) {
                return cliente;
            }
        }
        System.out.println("\n>> CLIENTE NÃO ENCONTRADO! <<\n");
        return null;
    }
}
