package entities;

public class Funcionario extends Pessoa{
    private String cargo;
    private Double salario;
    private String login;
    private String senha;
    private String nivelAcesso;

    public Funcionario(String nome, String cpf, String telefone, String endereco, String cargo, double salario, String login, String senha, String nivelAcesso) {
        super (nome,cpf,telefone,endereco);
        this.cargo = cargo;
        this.salario = salario;
        this.login = login;
        this.senha = senha;
        this.nivelAcesso = nivelAcesso;
    }

    public Funcionario() {}

    public String getCargo() {
        return "Cargo: "+ cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public Double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getNivelAcesso() {
        return nivelAcesso;
    }

    public void setNivelAcesso(String nivelAcesso) {
        this.nivelAcesso = nivelAcesso;
    }

    public void getTelefone(String telefone) {
    }

    @Override
    public String toString() {
        return "FUNCIONÁRIO ------------------------------\n" +
                "- Nome: " + nome + "\n" +
                "- CPF: " + cpf + "\n" +
                "- Telefone: " + telefone + "\n" +
                "- Endereco: " + endereco + "\n" +
                "- Cargo: " + cargo + "\n" +
                "- Salário: " + salario;
    }

    public void remove(Funcionario funcionario) {
    }
}
