package pattern.factory;
import model.Usuario;
public abstract class UsuarioFactory {
    public abstract Usuario criar(int id, String nome, String email, String senhaHash);
}
