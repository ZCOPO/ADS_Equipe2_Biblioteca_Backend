# UniBiblio — Antes e depois dos Design Patterns

## 1. Factory Method (criacional)
Antes: AuthService era uma classe vazia; Aluno, Bibliotecario e Administrador tinham construtores públicos.
```java
public class AuthService {
}
```
Depois: UsuarioFactory declara o método abstrato criar; três fábricas concretas sobrescrevem o método e escolhem a classe criada. AuthService delega a criação.
```java
return Objects.requireNonNull(factory).criar(id, nome, email, senhaHash);
```
Benefício: criação centralizada por tipo, perfil consistente na criação e menor acoplamento do serviço às classes concretas.

## 2. Strategy (comportamental)
Antes: FinanceiroService era vazio; Pagamento armazenava modalidade PIX ou DINHEIRO sem processamento.
```java
public class FinanceiroService {
}
```
Depois: PagamentoStrategy define registrar; PagamentoPix exige referência informada de PIX confirmado e PagamentoDinheiro verifica valor recebido e calcula troco. FinanceiroService delega e altera o estado da multa após sucesso.
```java
Pagamento pagamento = Objects.requireNonNull(estrategia)
    .registrar(id, BigDecimal.valueOf(multa.getValor()));
multa.setStatus(StatusMulta.ATENDIDA);
```
Benefício: algoritmos intercambiáveis sem alterar FinanceiroService.

## 3. Observer (comportamental)
Antes: AcervoService era vazio; Exemplar apenas armazenava seu status.
```java
public class AcervoService {
}
```
Depois: AcervoService mantém observadores por ID do livro, permite inscrição e cancelamento e notifica após devolver um exemplar emprestado.
```java
exemplar.setStatus(StatusExemplar.DISPONIVEL);
for (DisponibilidadeObserver observer : interessados.getOrDefault(livroId, List.of())) {
    // A implementação trata falhas individuais.
    observer.livroDisponivel(exemplar);
}
```
Benefício: o acervo não depende do canal de notificação. NotificacaoAluno entrega mensagem a um Consumer<String>.

## Validação
Execute mvn test com Java 21. DesignPatternsTest cobre criação de perfis, PIX, dinheiro, insuficiência de valor e notificação por livro.
Escopo: serviços em memória; DAO, endpoints, autenticação, persistência, confirmação real de PIX e envio real de notificações não foram implementados. A referência PIX deve ser previamente verificada por um operador autorizado. Os trechos depois são excertos; consulte os arquivos Java completos.
