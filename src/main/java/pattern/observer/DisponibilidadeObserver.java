package pattern.observer;
import model.Exemplar;
@FunctionalInterface
public interface DisponibilidadeObserver {
    void livroDisponivel(Exemplar exemplar);
}
