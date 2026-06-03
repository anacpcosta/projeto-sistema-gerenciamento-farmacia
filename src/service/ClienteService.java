package service;

import entities.Cliente;
import java.util.ArrayList;

public class ClienteService {
    private ArrayList<Cliente> clientes = new ArrayList<>();

    public void cadastrarCliente(Cliente cliente) {
        clientes.add(cliente);
        System.out.println("CLIENTE CADASTRADO COM SUCESSO!\n");
        System.out.println(cliente);
    }

    public void listarClientes() {
        for (Cliente cliente : clientes) {
            System.out.println("========= LISTA DE CLIENTES =========");
            System.out.println(cliente);
        }
    }

    public void atualizarCliente(String cpf, String telefone, String endereco) {
        for (Cliente cliente: clientes) {
            if (cliente.getCpf().equals(cpf)) {
                cliente.setTelefone(telefone);
                cliente.setEndereco(endereco);
                System.out.println("Telefone atualizado: " + cliente.getTelefone() + " para o cliente: " + cliente.getCpf());
                System.out.println("Endereço atualizado: " + cliente.getEndereco() + " para o cliente: " + cliente.getCpf());
                return;
            }
        }
        System.out.println("Cliente nao encontrado");
    }

    public void deletarCliente(String cpf) {
        for (Cliente cliente: clientes) {
            if (cliente.getCpf().equals(cpf)) {
                clientes.remove(cliente);
                System.out.println("Cliente removido: " + cliente.getCpf());
                return;
            }
        }
        System.out.println("Cliente nao encontrado");
    }
}
