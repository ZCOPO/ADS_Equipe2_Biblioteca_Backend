package pattern.strategy;
import model.Pagamento;
import model.enums.ModalidadePagamento;
import java.math.BigDecimal;
import java.time.LocalDate;
public class PagamentoPix implements PagamentoStrategy {
    private final String referenciaConfirmada;
    public PagamentoPix(String referenciaConfirmada) {
        if (referenciaConfirmada == null || referenciaConfirmada.isBlank())
            throw new IllegalArgumentException("Informe a referência do PIX confirmado.");
        this.referenciaConfirmada = referenciaConfirmada;
    }
    public String getReferenciaConfirmada() { return referenciaConfirmada; }
    @Override public Pagamento registrar(int id, BigDecimal valor) {
        return new Pagamento(id, valor.doubleValue(), LocalDate.now(), ModalidadePagamento.PIX);
    }
}
