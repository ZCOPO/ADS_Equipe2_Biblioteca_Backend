package pattern.strategy;
import model.Pagamento;
import java.math.BigDecimal;
public interface PagamentoStrategy {
    Pagamento registrar(int id, BigDecimal valor);
}
