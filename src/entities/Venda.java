package entities;

import java.util.List;

public class Venda {

    private String codigo;
    private Cliente cliente;
    private List<Medicamento> itens;
    private double valorTotal;

    public Venda() {}

    public Venda(String codigo, Cliente cliente, List<Medicamento> itens, double valorTotal) {
        this.codigo = codigo;
        this.cliente = cliente;
        this.itens = itens;
        this.valorTotal = valorTotal;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public List<Medicamento> getItens() {
        return itens;
    }

    public void setItens(List<Medicamento> itens) {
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
        return "VENDA REALIZADA:\n" +
                "- Codigo: " + codigo + "\n" +
                "- Cliente: " + cliente + "\n" +
                "- Itens: " + itens + "\n" +
                "- Valor Total: " + valorTotal;
    }
}
