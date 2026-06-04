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
        System.out.println("========= LISTA DE FUNCIONÁRIOS =========");
        for (Funcionario funcionario : funcionarios) {
            System.out.println(funcionario);
        }
        System.out.println("=========================================");
    }

    public void atualizarFuncionario(String cpf, String telefone, String endereco, String cargo, double salario) {
        for (Funcionario funcionario: funcionarios) {
            if (funcionario.getCpf().equals(cpf)) {
                funcionario.setTelefone(telefone);
                funcionario.setEndereco(endereco);
                funcionario.setCargo(cargo);
                funcionario.setSalario(salario);
                System.out.println("Telefone atualizado: " + funcionario.getTelefone());
                System.out.println("Endereço atualizado: " + funcionario.getEndereco());
                System.out.println("Cargo atualizado: " + funcionario.getCargo() + " para o cargo: " + funcionario.getCargo());
                System.out.println("Salario atualizado: " + funcionario.getSalario() + " para " + funcionario.getSalario());
                return;

            }
        }
        System.out.println("\n>> FUNCIONÁRIO NÃO ENCONTRADO! <<\n");
    }

    public void deletarCliente(String cpf) {
        for (Funcionario funcionario : funcionarios) {
            if (funcionario.getCpf().equals(cpf)) {
                funcionario.remove(funcionario);
                System.out.println("Funcionário removido: " + funcionario.getCpf());
                return;
            }
        }
        System.out.println("\n>> FUNCIONÁRIO NÃO ENCONTRADO! <<");
    }
}
