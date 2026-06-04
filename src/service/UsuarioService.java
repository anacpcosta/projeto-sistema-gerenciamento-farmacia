package service;

import entities.Usuario;
import java.util.ArrayList;

public class UsuarioService {

    private ArrayList<Usuario> usuarios = new ArrayList<>();

    public UsuarioService() {

        usuarios.add(
                new Usuario("admin", "123", "ADMINISTRADOR")
        );

        usuarios.add(
                new Usuario("gerente", "123", "GERENTE")
        );

        usuarios.add(
                new Usuario("func", "123", "FUNCIONÁRIO")
        );
    }

    public Usuario autenticar(String login, String senha) {

        for (Usuario usuario : usuarios) {

            if (usuario.getLogin().equals(login)
                    && usuario.getSenha().equals(senha)) {

                return usuario;
            }
        }

        return null;
    }
}
