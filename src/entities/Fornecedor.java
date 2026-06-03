package entities;

public class Fornecedor {
    private String nomeEmpresa;
    private String cnpj;
    private String telefone;
    private String endereco;

    public Fornecedor(String nomeEmpresa, String cnpj, String telefone, String endereco) {
        this.nomeEmpresa = nomeEmpresa;
        this.cnpj = cnpj;
        this.telefone = telefone;
        this.endereco = endereco;
    }

    public Fornecedor() {
    }

    public String getNomeEmpresa() {
        return nomeEmpresa;
    }

    public void setNomeEmpresa(String nomeEmpresa) {
        this.nomeEmpresa = nomeEmpresa;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    @Override
    public String toString() {
        return "FORNECEDOR -------------------\n" +
                "- Empresa: " + nomeEmpresa + "\n" +
                "- CNPJ: " + cnpj + "\n" +
                "- Telefone: " + telefone + "\n" +
                "- Endereco: " + endereco;
    }
}
