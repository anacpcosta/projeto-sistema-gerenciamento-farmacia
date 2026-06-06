package service;

import entities.Medicamento;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;

public class MedicamentoService {
    ArrayList<Medicamento> medicamentos = new ArrayList<>(
            Arrays.asList(

                    new Medicamento(
                            "MED001",
                            "Paracetamol 750mg",
                            12.50,
                            50,
                            "15/12/2026"
                    ),

                    new Medicamento(
                            "MED002",
                            "Dipirona 500mg",
                            8.90,
                            30,
                            "20/10/2026"
                    ),

                    new Medicamento(
                            "MED003",
                            "Amoxicilina 500mg",
                            25.00,
                            15,
                            "05/08/2026"
                    ),

                    new Medicamento(
                            "MED004",
                            "Ibuprofeno 600mg",
                            18.75,
                            5,
                            "30/09/2026"
                    ),

                    new Medicamento(
                            "MED005",
                            "Omeprazol 20mg",
                            22.40,
                            2,
                            "10/07/2026"
                    )

            )
    );

    public void cadastrarMedicamento(Medicamento medicamento) {
        medicamentos.add(medicamento);
        System.out.println("\n >> MEDICAMENTO CADASTRADO COM SUCESSO!<< \n");
        System.out.print(medicamento);
        System.out.println("\n-----------------------------------");
    }

    public void listarMedicamento() {
        System.out.println("===== LISTA DE MEDICAMENTOS =====");
        for (Medicamento medicamento : medicamentos) {
            System.out.println(medicamento);
        System.out.println("==================================");
    }
}

    public void atualizarMedicamento(String codMedicamento, int novoPreco) {
        for (Medicamento medicamento: medicamentos) {
            if (medicamento.getCodigo().equals(codMedicamento)) {
                medicamento.setPreco(novoPreco);
                System.out.println("Medicamento atualizado: " + medicamento.getCodigo());
                return;
            }
        }
    }

    public void deletarMedicamento(String codMedicamento) {
        for (Medicamento medicamento: medicamentos) {
            if (medicamento.getCodigo().equals(codMedicamento)) {
                medicamento.remove(medicamento);
                System.out.println("Medicamento deletado: " + medicamento.getCodigo());
                return;
            }
        }
    }

    public Medicamento buscarPorCodigo(String codigo) {

        for (Medicamento medicamento : medicamentos) {

            if (Objects.equals(medicamento.getCodigo(), codigo)) {
                return medicamento;
            }
        }

        return null;
    }

    public void consultarEstoque(String codigo) {

        Medicamento medicamento =
                buscarPorCodigo(codigo);

        if (medicamento == null) {

            System.out.println("Medicamento não encontrado.");
            return;
        }

        System.out.println("Medicamento: "
                + medicamento.getNome());

        System.out.println("Quantidade disponível: "
                + medicamento.getQuantidadeEstoque());
    }

    // VERIFICAR ESTOQUE BAIXO
    public void verificarEstoqueBaixo() {

        System.out.println("\n=== ESTOQUE BAIXO ===");

        for (Medicamento medicamento : medicamentos) {

            if (medicamento.getQuantidadeEstoque() <= 5) {

                System.out.println(
                        medicamento.getNome()
                                + " - Quantidade: "
                                + medicamento.getQuantidadeEstoque()
                );
            }
        }
    }

    // ATUALIZA O ESTOQUE APÓS VENDA
    public boolean realizarVenda(
    String codigo,
    int quantidadeVendida) {

        Medicamento medicamento =
                buscarPorCodigo(codigo);

        if (medicamento == null) {

            System.out.println("Medicamento não encontrado.");
            return false;
        }

        if (medicamento.getQuantidadeEstoque()
                <= quantidadeVendida) {

            System.out.println(
                    "Estoque insuficiente!"
            );

            return false;
        }

        medicamento.setQuantidadeEstoque(
                medicamento.getQuantidadeEstoque()
                        - quantidadeVendida
        );

        System.out.println(
                "Venda realizada com sucesso!"
        );

        return true;
    }

    public ArrayList<Medicamento> getMedicamentos() {
        return medicamentos;
    }
}


