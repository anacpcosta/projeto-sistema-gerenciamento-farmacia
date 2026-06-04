package service;

import entities.Medicamento;
import java.util.ArrayList;
import java.util.Objects;

public class MedicamentoService {
    private ArrayList<Medicamento> medicamentos = new ArrayList<>();

    public void cadastrarMedicamento(Medicamento medicamento) {
        medicamentos.add(medicamento);
        System.out.println("\n >> MEDICAMENTO CADASTRADO COM SUCESSO!<< \n");
        System.out.print(medicamento);
        System.out.println("\n-----------------------------------");
    }

    public void listarMedicamento() {
        for (Medicamento medicamento : medicamentos) {
            System.out.println("===== LISTA DE MEDICAMENTOS =====");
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


