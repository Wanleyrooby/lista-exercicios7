package exercicio3;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Principal3 {
    public static void main(String[] args) {
        List<Funcionario> funcionarios = new ArrayList<>();

        Gerente gerente = new Gerente("Wanley Alexis", BigDecimal.valueOf(90000));
        Desenvolvedor dev = new Desenvolvedor("Rooby Alexis", BigDecimal.valueOf(60000));

        funcionarios.add(gerente);
        funcionarios.add(dev);

        for (Funcionario f: funcionarios) {
            System.out.println(f.exibir());
        }


    }
}
