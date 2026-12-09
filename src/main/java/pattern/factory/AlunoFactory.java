package pattern.factory;
import model.Aluno;
import model.enums.Perfil;
public class AlunoFactory extends UsuarioFactory {
    private final String matricula, curso, endereco;
    public AlunoFactory(String matricula, String curso, String endereco) {
        this.matricula = matricula; this.curso = curso; this.endereco = endereco;
    }
    @Override public Aluno criar(int id, String nome, String email, String senhaHash) {
        return new Aluno(id, nome, email, senhaHash, Perfil.ALUNO, matricula, curso, endereco);
    }
}
