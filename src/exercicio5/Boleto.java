package exercicio5;

public class Boleto extends FormaPagamento {

    private String codigoBarras;

    public Boleto(String codigoBarras) {
        this.codigoBarras = codigoBarras;
    }

    @Override
    public void validarPagamento() throws PagamentoInvalidoException {
        if (!codigoBarras.matches("\\d{47}")) {
            throw new PagamentoInvalidoException("Código de barras do boleto inválido (deve ter 47 dígitos).");
        }
    }
}
