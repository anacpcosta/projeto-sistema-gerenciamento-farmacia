package service;

import entities.Funcionario;
import java.util.ArrayList;
import java.util.Arrays;

public class FuncionarioService {
    ArrayList<Funcionario> funcionarios = new ArrayList<>(
            Arrays.asList(
                    new Funcionario(
                            "Pedro Lima",
                            "555",
                            "(83) 99999-5555",
                            "Rua Principal, 500",
                            "Administrador",
                            6000.00,
                            "admin",
                            "123",
                            "ADMIN"
                    ),
                    new Funcionario(
                            "João Silva",
                            "111",
                            "(83) 99999-1111",
                            "Rua das Flores, 100",
                            "Gerente",
                            4500.00,
                            "gerente",
                            "123",
                            "GERENTE"
                    ),
                    new Funcionario(
                            "Maria Oliveira",
                            "222",
                            "(83) 99999-2222",
                            "Av. Central, 200",
                            "Atendente",
                            1800.00,
                            "func",
                            "123",
                            "FUNCIONARIO"
                    ),
                    new Funcionario(
                            "Carlos Santos",
                            "333",
                            "(83) 99999-3333",
                            "Rua do Comércio, 300",
                            "Farmacêutico",
                            3500.00,
                            "carlos",
                            "123",
                            "FUNCIONARIO"
                    ),
                    new Funcionario(
                            "Ana Costa",
                            "444",
                            "(83) 99999-4444",
                            "Rua da Paz, 400",
                            "Caixa",
                            1700.00,
                            "ana",
                            "123",
                            "FUNCIONARIO"
                    )
            )
    );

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

    public Funcionario buscaPorCpf(String cpf) {
        for (Funcionario funcionario : funcionarios) {
            if (funcionario.getCpf().equals(cpf)) {
                funcionario.remove(funcionario);
                System.out.println("Funcionário encontrado: " + funcionario.getCpf());
                return funcionario;
            }
        }
        System.out.println("\n>> FUNCIONÁRIO NÃO ENCONTRADO! <<");
        return null;
    }
}