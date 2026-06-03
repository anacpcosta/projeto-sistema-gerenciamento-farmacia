package service;

import entities.Funcionario;
import java.util.ArrayList;

public class FuncionarioService {
    private ArrayList<Funcionario> funcionarios = new ArrayList<>();

    public void cadastrarFuncionario(Funcionario funcionario) {
        funcionarios.add(funcionario);
        System.out.println("\n>> FUNCIONÁRIO CADASTRADO COM SUCESSO!<<\n");
        System.out.print(funcionario);
        System.out.println("\n-------------------------------------");
    }

    public void listarFuncionarios() {
        for (Funcionario funcionario : funcionarios) {
            System.out.println("========= LISTA DE FUNCIONÁRIOS =========");
            System.out.println(funcionario);
        }
    }

    public void atualizarFuncionario(String cpf, String telefone, String endereco, String cargo) {
        for (Funcionario funcionario: funcionarios) {
            if (funcionario.getCpf().equals(cpf)) {
                funcionario.setTelefone(telefone);
                funcionario.setEndereco(endereco);
                funcionario.setCargo(cargo);
                System.out.println("Telefone atualizado: " + funcionario.getTelefone() + " para o funcionário: " + funcionario.getCpf());
                System.out.println("Endereço atualizado: " + funcionario.getEndereco() + " para o funcionário: " + funcionario.getCpf());
                System.out.println("Cargo atualizado: " + funcionario.getCargo() + " para o cargo: " + funcionario.getCargo());
                return;

            }
        }
        System.out.println("Funcionário não encontrado");
    }

    public void deletarCliente(String cpf) {
        for (Funcionario funcionario : funcionarios) {
            if (funcionario.getCpf().equals(cpf)) {
                funcionario.remove(funcionario);
                System.out.println("Funcionário removido: " + funcionario.getCpf());
                return;
            }
        }
        System.out.println("Cliente nao encontrado");
    }
}
