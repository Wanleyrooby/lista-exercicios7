package exercicio4;

public interface IMeioTransporte {

    void acelerar(int incremento) throws OperacaoInvalidaException;

    void frear(int decremento) throws OperacaoInvalidaException;

    int getVelocidadeAtual();
}
