package service;

import entities.Funcionario;

    public class FolhaPagamentoService {

        public void gerarFolha(Funcionario funcionario) {

        double salarioBase = funcionario.getSalario();

        double valorDia = salarioBase / 30;

        double salarioLiquido = salarioBase;

        System.out.println("\n===== FOLHA DE PAGAMENTO =====");
        System.out.println("Funcionário: " + funcionario.getNome());
        System.out.println("Cargo: " + funcionario.getCargo());
        System.out.println("Salário Base: R$ " + salarioBase);
        System.out.println("Salário Líquido: R$ " + salarioLiquido);
    }
}
