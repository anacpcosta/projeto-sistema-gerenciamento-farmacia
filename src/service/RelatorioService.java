package service;

import entities.Medicamento;
import entities.Venda;

import java.time.LocalDate;
import java.util.ArrayList;

public class RelatorioService {

    public void relatorioEstoque(ArrayList<Medicamento> medicamentos) {

        System.out.println("\n===== RELATÓRIO DE ESTOQUE =====");

        for (Medicamento medicamento : medicamentos) {

            System.out.println("Código: " + medicamento.getCodigo());
            System.out.println("Nome: " + medicamento.getNome());
            System.out.println("Quantidade: " + medicamento.getQuantidadeEstoque());
            System.out.println("-----------------------------");
        }
    }

    public void relatorioVendas(ArrayList<Venda> vendas) {

        System.out.println("\n===== RELATÓRIO DE VENDAS =====");

        double total = 0;

        for (Venda venda : vendas) {

            System.out.println("Cliente: " + venda.getCliente().getNome());
            System.out.println("Valor: R$ " + venda.getValorTotal());

            total += venda.getValorTotal();
        }

        System.out.println("\nTotal vendido: R$ " + total);
    }

    public void relatorioProdutosVencidos(
            ArrayList<Medicamento> medicamentos) {

        System.out.println("\n===== PRODUTOS VENCIDOS =====");

        LocalDate hoje = LocalDate.now();

        for (Medicamento medicamento : medicamentos) {

            if (medicamento.getDataValidade().intern().isEmpty()) {

                System.out.println("Código: " + medicamento.getCodigo());
                System.out.println("Nome: " + medicamento.getNome());
                System.out.println("Validade: "
                        + medicamento.getDataValidade());

                System.out.println("-------------------------");
            }
        }
    }

    public void relatorioLucroMensal(
            ArrayList<Venda> vendas) {

        double lucro = 0;

        for (Venda venda : vendas) {

            lucro += venda.getValorTotal();
        }

        System.out.println("\n===== LUCRO MENSAL =====");
        System.out.println("Lucro Total: R$ " + lucro);
    }
}