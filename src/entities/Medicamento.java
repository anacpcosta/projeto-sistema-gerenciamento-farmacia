package entities;

public class Medicamento {
        private String codigo;
        private String nome;
        private double preco;
        private int quantidadeEstoque;
        private String dataValidade;

        public Medicamento(String codigo, String nome, double preco, int quantidadeEstoque, String dataValidade) {
                this.codigo = codigo;
                this.nome = nome;
                this.preco = preco;
                this.quantidadeEstoque = quantidadeEstoque;
                this.dataValidade = dataValidade;
        }

        public String getCodigo() {
                return codigo;
        }

        public void setCodigo(String codigo) {
                this.codigo = codigo;
        }

        public String getNome() {
                return nome;
        }

        public void setNome(String nome) {
                this.nome = nome;
        }

        public double getPreco() {
                return preco;
        }

        public void setPreco(double preco) {
                this.preco = preco;
        }

        public int getQuantidadeEstoque() {
                return quantidadeEstoque;
        }

        public void setQuantidadeEstoque(int quantidadeEstoque) {
                this.quantidadeEstoque = quantidadeEstoque;
        }

        public String getDataValidade() {
                return dataValidade;
        }

        public void setDataValidade(String dataValidade) {
                this.dataValidade = dataValidade;
        }

        public Medicamento() {
        }

        @Override
        public String toString() {
                return "MEDICAMENTO -------------------" + "\n" +
                        "- Codigo: " + codigo + "\n" +
                        "- Nome: " + nome + "\n" +
                        "- Preço: " + preco + "\n" +
                        "- Quantidade em estoque: " + quantidadeEstoque + "\n" +
                        "- Data de validade: " + dataValidade;
        }

    public void remove(Medicamento medicamento) {

    }
}
