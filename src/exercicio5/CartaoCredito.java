package exercicio5;

public class CartaoCredito extends FormaPagamento {

    private String numeroCartao;
    private String cvv;

    public CartaoCredito(String numeroCartao, String cvv) {
        this.numeroCartao = numeroCartao;
        this.cvv = cvv;
    }

    @Override
    public void validarPagamento() throws PagamentoInvalidoException {
        if (!numeroCartao.matches("\\d{16}")) {
            throw new PagamentoInvalidoException("Número de cartão inválido (deve ter 16 dígitos).");
        }
        if (!cvv.matches("\\d{3}")) {
            throw new PagamentoInvalidoException("CVV inválido (deve ter 3 dígitos).");
        }
    }
}
