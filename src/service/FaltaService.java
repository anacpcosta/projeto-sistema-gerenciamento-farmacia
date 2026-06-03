package service;

import entities.Falta;

import java.util.ArrayList;

public class FaltaService {

    private ArrayList<Falta> faltas = new ArrayList<>();

    public void registrarFalta(Falta falta) {
        faltas.add(falta);
        System.out.println("Falta registrada com sucesso!");
    }

    public void listarFaltas() {

        if (faltas.isEmpty()) {
            System.out.println("Nenhuma falta registrada.");
            return;
        }

        for (Falta falta : faltas) {
            System.out.println(falta);
            System.out.println("------------------");
        }
    }
}