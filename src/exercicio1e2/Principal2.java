package exercicio1e2;

public class Principal2 {
    public static void main(String[] args) {
        Produto p1 = new Produto("Smartphone", 2000.00, 5);


        System.out.println("Preço original: R$ " + p1.getPreco());

        // Aplicando desconto válido
        p1.aplicarDesconto(10);
        System.out.println("Após 10% de desconto: R$ " + p1.getPreco());

        // Outro desconto válido
        p1.aplicarDesconto(50);
        System.out.println("Após 50% de desconto: R$ " + p1.getPreco());

        // Tentando desconto inválido
        try {
            p1.aplicarDesconto(60);
        } catch (DescontoInvalidoException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        // Outro desconto inválido
        try {
            p1.aplicarDesconto(-5);
        } catch (DescontoInvalidoException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
