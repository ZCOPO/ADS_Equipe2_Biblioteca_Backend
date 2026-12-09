package service;
import model.Exemplar;
import model.enums.StatusExemplar;
import pattern.observer.DisponibilidadeObserver;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
public class AcervoService {
    private final Map<Integer, List<DisponibilidadeObserver>> interessados = new ConcurrentHashMap<>();
    public void inscrever(int livroId, DisponibilidadeObserver observer) {
        interessados.computeIfAbsent(livroId, k -> new CopyOnWriteArrayList<>()).add(Objects.requireNonNull(observer));
    }
    public void cancelar(int livroId, DisponibilidadeObserver observer) {
        List<DisponibilidadeObserver> lista = interessados.get(livroId);
        if (lista != null) lista.remove(observer);
    }
    public void devolver(Exemplar exemplar) {
        if (exemplar.getStatus() != StatusExemplar.EMPRESTADO)
            throw new IllegalStateException("Exemplar não emprestado.");
        int livroId = exemplar.getLivro().getId();
        exemplar.setStatus(StatusExemplar.DISPONIVEL);
        for (DisponibilidadeObserver observer : interessados.getOrDefault(livroId, List.of())) {
            try { observer.livroDisponivel(exemplar); }
            catch (RuntimeException e) { java.util.logging.Logger.getLogger(AcervoService.class.getName()).log(java.util.logging.Level.WARNING, "Falha na notificação", e); }
        }
    }
}
