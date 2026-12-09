package pattern.strategy;
import model.Pagamento;
import model.enums.ModalidadePagamento;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;
public class PagamentoDinheiro implements PagamentoStrategy {
    private final BigDecimal recebido;
    public PagamentoDinheiro(BigDecimal recebido) { this.recebido = Objects.requireNonNull(recebido); }
    public BigDecimal calcularTroco(BigDecimal valor) {
        if (recebido.compareTo(valor) < 0) throw new IllegalArgumentException("Dinheiro insuficiente.");
        return recebido.subtract(valor);
    }
    @Override public Pagamento registrar(int id, BigDecimal valor) {
        calcularTroco(valor);
        return new Pagamento(id, valor.doubleValue(), LocalDate.now(), ModalidadePagamento.DINHEIRO);
    }
}
