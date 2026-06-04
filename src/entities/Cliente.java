package entities;

public class Cliente extends Pessoa{

    public Cliente (String nome, String cpf,String telefone, String endereco){
        super(nome,cpf,telefone,endereco);
    }

    public Cliente() {
        super();
    }

    @Override
    public String toString() {
        return "CLIENTE\n" +
                "- Nome: " + nome + "\n" +
                "- CPF: " + cpf + "\n" +
                "- Endereco: " + endereco + "\n" +
                "- Telefone: " + telefone + "\n";
    }
}

