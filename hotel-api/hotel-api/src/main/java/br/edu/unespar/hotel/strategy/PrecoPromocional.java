package br.edu.unespar.hotel.strategy;

public class PrecoPromocional implements EstrategiaPreco {

    private static final double DESCONTO = 0.30;

    @Override
    public double calcular(double valorDiaria, int dias) {
        return valorDiaria * dias * (1 - DESCONTO);
    }
}
