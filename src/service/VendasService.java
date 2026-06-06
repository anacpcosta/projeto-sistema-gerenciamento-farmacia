package service;

import entities.Venda;

import java.util.ArrayList;

public class VendasService {
    private ArrayList<Venda> vendas = new ArrayList<>();
    public void realizarVenda(Venda venda) {
        vendas.add(venda);

    }

    public void listarVendas() {
        System.out.println("====== VENDAS REALIZADAS ======");
        for (Venda vendasService : vendas){
            System.out.println(vendasService);
        }
        System.out.println("===============================");
    }
}
