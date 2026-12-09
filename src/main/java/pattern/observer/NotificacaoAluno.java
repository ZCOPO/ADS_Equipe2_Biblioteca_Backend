package pattern.observer;
import model.Aluno;
import model.Exemplar;
import java.util.Objects;
import java.util.function.Consumer;
public class NotificacaoAluno implements DisponibilidadeObserver {
    private final Aluno aluno;
    private final Consumer<String> destino;
    public NotificacaoAluno(Aluno aluno, Consumer<String> destino) {
        this.aluno = Objects.requireNonNull(aluno);
        this.destino = Objects.requireNonNull(destino);
    }
    @Override public void livroDisponivel(Exemplar exemplar) {
        destino.accept(aluno.getNome() + ", livro disponível: " + exemplar.getLivro().getTitulo());
    }
}
