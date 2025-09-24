package exercicio5;

import java.util.regex.Pattern;

public class Pix extends FormaPagamento {

    private String chavePix;

    public Pix(String chavePix) {
        this.chavePix = chavePix;
    }

    @Override
    public void validarPagamento() throws PagamentoInvalidoException {

        boolean emailValido = Pattern.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$", chavePix);
        boolean telefoneValido = chavePix.matches("\\d{11}"); // ex.: 11987654321
        boolean cpfValido = chavePix.matches("\\d{11}");

        if (!(emailValido || telefoneValido || cpfValido)) {
            throw new PagamentoInvalidoException("Chave Pix inválida (não é CPF, telefone ou email válido).");
        }
    }
}
