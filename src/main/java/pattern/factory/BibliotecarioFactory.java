package pattern.factory;
import model.Bibliotecario;
import model.enums.Perfil;
public class BibliotecarioFactory extends UsuarioFactory {
    @Override public Bibliotecario criar(int id, String nome, String email, String senhaHash) {
        return new Bibliotecario(id, nome, email, senhaHash, Perfil.BIBLIOTECARIO);
    }
}
