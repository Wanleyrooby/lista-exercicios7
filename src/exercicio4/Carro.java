package exercicio4;

public class Carro implements IMeioTransporte {

    private static final int LIMITE = 180;
    private int velocidadeAtual = 0;

    @Override
    public void acelerar(int incremento) throws OperacaoInvalidaException {
        if (velocidadeAtual + incremento > LIMITE) {
            throw new OperacaoInvalidaException("Carro não pode ultrapassar " + LIMITE + " km/h!");
        }
        velocidadeAtual += incremento;
    }

    @Override
    public void frear(int decremento) throws OperacaoInvalidaException {
        if (velocidadeAtual - decremento < 0) {
            throw new OperacaoInvalidaException("Carro não pode ter velocidade negativa!");
        }
    }

    @Override
    public int getVelocidadeAtual() {
        return velocidadeAtual;
    }

    @Override
    public String toString() {
        return "Carro";
    }
}
