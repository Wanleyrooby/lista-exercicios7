package exercicio4;

public class Trem implements IMeioTransporte {

    private static final int LIMITE = 300;
    private int velocidadeAtual = 0;


    @Override
    public void acelerar(int incremento) throws OperacaoInvalidaException {
        if (velocidadeAtual + incremento > LIMITE) {
            throw new OperacaoInvalidaException("Trem não pode ultrapassar " + LIMITE + " km/h!");
        }
        velocidadeAtual += incremento;
    }

    @Override
    public void frear(int decremento) throws OperacaoInvalidaException {
        if (velocidadeAtual - decremento < 0) {
            throw new OperacaoInvalidaException("Trem não pode ter velocidade negativa!");
        }
        velocidadeAtual -= decremento;
    }

    @Override
    public int getVelocidadeAtual() {
        return velocidadeAtual;
    }

    @Override
    public String toString() {
        return "Trem";
    }
}
