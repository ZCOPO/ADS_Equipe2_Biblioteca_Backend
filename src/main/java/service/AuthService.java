package service;
import java.util.Objects;
import model.Usuario;
import pattern.factory.UsuarioFactory;
public class AuthService {
    // Criação interna; autorização e hashing devem ocorrer antes desta chamada.
    public Usuario criarUsuario(UsuarioFactory factory, int id, String nome, String email, String senhaHash) {
        return Objects.requireNonNull(factory).criar(id, nome, email, senhaHash);
    }
}
