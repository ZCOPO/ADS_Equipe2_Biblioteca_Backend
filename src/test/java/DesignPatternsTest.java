import org.junit.Test;
import static org.junit.Assert.*;
import model.*;
import model.enums.*;
import service.*;
import pattern.factory.*;
import pattern.strategy.*;
import pattern.observer.*;
import java.math.BigDecimal;
import java.util.ArrayList;
public class DesignPatternsTest {
    @Test public void factoryCriaPerfis() {
        AuthService service = new AuthService();
        assertTrue(service.criarUsuario(new AlunoFactory("1","ADS","Rua A"),1,"Ana","a@teste","hash") instanceof Aluno);
        assertEquals(Perfil.BIBLIOTECARIO, service.criarUsuario(new BibliotecarioFactory(),2,"B","b@teste","hash").getPerfil());
        assertEquals(Perfil.ADMINISTRADOR, service.criarUsuario(new AdministradorFactory(),3,"C","c@teste","hash").getPerfil());
    }
    @Test public void strategyRegistraPagamentos() {
        FinanceiroService service = new FinanceiroService();
        Multa pix = new Multa(1,2,3,6,StatusMulta.ATIVA);
        assertEquals(ModalidadePagamento.PIX, service.quitarMulta(1,pix,new PagamentoPix("confirmado")).getModalidade());
        assertEquals(StatusMulta.ATENDIDA,pix.getStatus());
        Multa dinheiro = new Multa(2,2,3,6,StatusMulta.ATIVA);
        PagamentoDinheiro estrategia = new PagamentoDinheiro(new BigDecimal("10"));
        assertEquals(new BigDecimal("4"),estrategia.calcularTroco(new BigDecimal("6")));
        assertEquals(ModalidadePagamento.DINHEIRO,service.quitarMulta(2,dinheiro,estrategia).getModalidade());
    }
    @Test public void dinheiroInsuficienteNaoQuita() {
        Multa multa = new Multa(1,2,3,6,StatusMulta.ATIVA);
        try { new FinanceiroService().quitarMulta(1,multa,new PagamentoDinheiro(BigDecimal.ONE)); fail(); }
        catch (IllegalArgumentException esperado) { assertEquals(StatusMulta.ATIVA,multa.getStatus()); }
    }
    @Test public void observerNotificaInteressados() {
        AcervoService acervo = new AcervoService();
        Livro livro = new Livro(1,"Java","Autor","ISBN","TI",2026);
        Exemplar exemplar = new Exemplar("123",livro,StatusExemplar.EMPRESTADO);
        Aluno aluno = new AlunoFactory("1","ADS","Rua A").criar(1,"Ana","a@teste","hash");
        ArrayList<String> mensagens = new ArrayList<>();
        acervo.inscrever(1,new NotificacaoAluno(aluno,mensagens::add));
        acervo.inscrever(2,e -> fail("Livro diferente"));
        acervo.devolver(exemplar);
        assertEquals(StatusExemplar.DISPONIVEL,exemplar.getStatus());
        assertEquals(1,mensagens.size());
        assertTrue(mensagens.get(0).contains("Java"));
    }
}
