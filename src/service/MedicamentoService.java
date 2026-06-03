package service;

import entities.Medicamento;
import java.util.ArrayList;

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
            System.out.println("========= LISTA DE MEDICAMENTOS =========");
            System.out.println(medicamento);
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

}
