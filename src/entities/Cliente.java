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
        return "CLIENTE ----------------------------------------------------------------------------" +
                "nome: " + nome + '\'' +
                ", cpf: " + cpf + '\'' +
                ", endereco: " + endereco + '\'' +
                ", telefone: " + telefone + '\'';
    }
}

