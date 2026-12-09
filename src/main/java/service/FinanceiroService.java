package service;
import java.math.BigDecimal;
import java.util.Objects;
import model.Multa;
import model.Pagamento;
import model.enums.StatusMulta;
import pattern.strategy.PagamentoStrategy;
public class FinanceiroService {
    public Pagamento quitarMulta(int id, Multa multa, PagamentoStrategy estrategia) {
        Objects.requireNonNull(multa);
        if (multa.getStatus() != StatusMulta.ATIVA || !Double.isFinite(multa.getValor()) || multa.getValor() <= 0)
            throw new IllegalArgumentException("Multa inválida ou não ativa.");
        Pagamento pagamento = Objects.requireNonNull(estrategia).registrar(id, BigDecimal.valueOf(multa.getValor()));
        multa.setStatus(StatusMulta.ATENDIDA);
        return pagamento;
    }
}
