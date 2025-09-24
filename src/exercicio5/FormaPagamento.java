package exercicio5;

import java.math.BigDecimal;

public abstract class FormaPagamento {

    public abstract void validarPagamento() throws PagamentoInvalidoException;

    public final void processarPagamento(BigDecimal valor) throws PagamentoInvalidoException {
        validarPagamento();
        System.out.println(getClass().getSimpleName() + " processando pagamento de R$ " + valor);
    }
}
