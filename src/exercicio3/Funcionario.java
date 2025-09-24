package exercicio3;

import java.math.BigDecimal;

public abstract class Funcionario {

    protected String nome;
    protected BigDecimal salario;

    public Funcionario(String nome, BigDecimal salario) {
        if (salario == null) {
            throw new IllegalArgumentException("Salário não pode ser nulo.");
        }
        if (salario.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Salário não pode ser negativo.");
        }
        this.nome = nome;
        this.salario = salario;
    }

    public BigDecimal getSalario() {
        return salario;
    }

    public String getNome() {
        return nome;
    }

    // Método abstrato que as subclasses deverão implementar
    public abstract BigDecimal calcularBonus();

    public String exibir() {
        return String.format("Nome: %s | Bônus: R$ %.2f",
                nome,
                calcularBonus().doubleValue());
    }
}
