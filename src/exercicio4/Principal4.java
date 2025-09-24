package exercicio4;

import java.util.ArrayList;
import java.util.List;

public class Principal4 {
    public static void main(String[] args) {
        List<IMeioTransporte> meios = new ArrayList<>();
        meios.add(new Carro());
        meios.add(new Bicicleta());
        meios.add(new Trem());

        for (IMeioTransporte meio : meios) {
            try {
                System.out.println("*** Testando: " + meio);

                meio.acelerar(50);
                System.out.println(meio + " acelerou: " + meio.getVelocidadeAtual() + " km/h");

                meio.frear(20);
                System.out.println(meio + " freiou: " + meio.getVelocidadeAtual() + " km/h");

                // Forçando exceção em alguns casos
                meio.frear(1000);

            } catch (OperacaoInvalidaException e) {
                System.out.println("Erro em " + meio + ": " + e.getMessage());
            }

            System.out.println();
        }
    }
}
