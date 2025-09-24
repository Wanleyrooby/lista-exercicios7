package exercicio5;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Principal5 {
    public static void main(String[] args) {

        List<FormaPagamento> formas = new ArrayList<>();
        formas.add(new CartaoCredito("1234567812345678", "123")); // válido
        formas.add(new Boleto("23793381286007700089304696460008715000000100")); // válido (47 dígitos)
        formas.add(new Pix("alex@email.com")); // válido
        formas.add(new CartaoCredito("1234", "99")); // inválido para teste
        formas.add(new Pix("chave_invalida")); // inválido para teste

        for (FormaPagamento forma : formas) {
            try {
                forma.processarPagamento(new BigDecimal("250.00"));
                System.out.println("Pagamento realizado com sucesso!\n");
            } catch (PagamentoInvalidoException e) {
                System.out.println("Erro ao processar " + forma.getClass().getSimpleName() + ": " + e.getMessage() + "\n");
            }
        }
    }
}
