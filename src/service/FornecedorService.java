package service;

import entities.Fornecedor;
import java.util.ArrayList;

public class FornecedorService {
    private ArrayList<Fornecedor> fornecedores = new ArrayList<>();

    public void cadastrarFornecedor(Fornecedor fornecedor){
        fornecedores.add(fornecedor);
        System.out.println("\nFORNECEDOR CADASTRADO COM SUCESSO!\n");
        System.out.println(fornecedor);
        System.out.println("\n-------------------------------------");
    }

    public void listarFornecedores() {
        for (Fornecedor fornecedor : fornecedores) {
            System.out.println("========= LISTA DE FORNECEDORES =========");
            System.out.println(fornecedor);
        }
    }

    public void atualizarFornecedor(String nomeEmpresa, String cnpj, String telefone, String endereco){
        for (Fornecedor fornecedore: fornecedores){
            if (fornecedore.getCnpj().equals(cnpj)){
                fornecedore.setNomeEmpresa(nomeEmpresa);
                fornecedore.setTelefone(telefone);
                fornecedore.setEndereco(endereco);
                System.out.println("Fornecedor atualizado: " + fornecedore.getCnpj());
                return;
            }
        }
    }
    public void deletarFornecedor(String cnpj){
        for (Fornecedor fornecedore: fornecedores){
            if (fornecedore.getCnpj().equals(cnpj)){
                fornecedores.remove(fornecedore);
                System.out.println("Fornecedor deletado: " + fornecedore.getCnpj());
                return;
            }
        }
    }
}
