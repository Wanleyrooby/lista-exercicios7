package exercicio4;

public class Bicicleta implements IMeioTransporte {

    private static final int LIMITE = 40;
    private int velocidadeAtual = 0;

    @Override
    public void acelerar(int incremento) throws OperacaoInvalidaException {
        if (velocidadeAtual + incremento > LIMITE) {
            throw new OperacaoInvalidaException("Bicicleta não pode ultrapassar " + LIMITE + " km/h!");
        }
        velocidadeAtual += incremento;
    }

    @Override
    public void frear(int decremento) throws OperacaoInvalidaException {
        if (velocidadeAtual - decremento < 0) {
            throw new OperacaoInvalidaException("Bicicleta não pode ter velocidade negativa!");
        }
    }

    @Override
    public int getVelocidadeAtual() {
        return velocidadeAtual;
    }

    @Override
    public String toString() {
        return "Bicicleta";
    }
}
