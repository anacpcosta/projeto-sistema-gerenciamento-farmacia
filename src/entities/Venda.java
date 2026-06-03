package entities;

import java.util.List;

public class Venda {

    private int codigo;
    private Cliente cliente;
    private List<ItemVenda> itens;
    private double valorTotal;

    public Venda(int codigo, Cliente cliente, List<ItemVenda> itens, double valorTotal) {
        this.codigo = codigo;
        this.cliente = cliente;
        this.itens = itens;
        this.valorTotal = valorTotal;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public List<ItemVenda> getItens() {
        return itens;
    }

    public void setItens(List<ItemVenda> itens) {
        this.itens = itens;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(double valorTotal) {
        this.valorTotal = valorTotal;
    }

    @Override
    public String toString() {
        return "VENDA REALIZADA:" + "\n" +
                "Codigo=" + codigo + "\n" +
                "Cliente=" + cliente + "\n" +
                "Itens=" + itens + "\n" +
                "ValorcTotal=" + valorTotal;
    }
}
