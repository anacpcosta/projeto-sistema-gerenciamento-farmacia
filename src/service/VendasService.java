package service;

import entities.Venda;

import java.util.ArrayList;

public class VendasService {
    private ArrayList<Venda> vendas = new ArrayList<>();
    public void realizarVenda(Venda venda) {

    }

    public void listarVendas() {
        for (Venda vendasService : vendas){
            System.out.println("====== VENDAS REALIZADAS ======");
            System.out.println(vendasService);
        }

    }
}
