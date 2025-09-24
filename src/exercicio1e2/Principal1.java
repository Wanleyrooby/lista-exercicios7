package exercicio1e2;

public class Principal1 {
    public static void main(String[] args) {
        try {
            // Criando um produto válido
            Produto p1 = new Produto("Notebook", 3500.00, 10);
            System.out.println("exercicio1e2.Produto criado com sucesso: \n" + p1);

            // Alterando valores válidos
            p1.setPreco(2999.99);
            p1.setQuantidadeEmEstoque(15);
            p1.setNome("Notebook Gamer");
            System.out.println("\nApós alterações válidas: \n" + p1);

            // Tentando atribuições inválidas
            System.out.println("\n--- Testando atribuições inválidas ---");

            try {
                p1.setPreco(-1000);
            } catch (IllegalArgumentException e) {
                System.out.println("Erro: " + e.getMessage());
            }

            try {
                p1.setQuantidadeEmEstoque(-5);
            } catch (IllegalArgumentException e) {
                System.out.println("Erro: " + e.getMessage());
            }

            try {
                p1.setNome("");
            } catch (IllegalArgumentException e) {
                System.out.println("Erro: " + e.getMessage());
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Falha ao criar produto: " + e.getMessage());
        }
    }
}

