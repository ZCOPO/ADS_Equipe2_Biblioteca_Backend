package pattern.factory;
import model.Administrador;
import model.enums.Perfil;
public class AdministradorFactory extends UsuarioFactory {
    @Override public Administrador criar(int id, String nome, String email, String senhaHash) {
        return new Administrador(id, nome, email, senhaHash, Perfil.ADMINISTRADOR);
    }
}
