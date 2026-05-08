package br.edu.tecprog.exercicio2.model;

public class PagamentoDinheiro implements Pagamento {

    private double valor;
    private static final double DESCONTO = 0.10; // 10%

    public PagamentoDinheiro(double valor) {
        this.valor = valor;
    }

    @Override
    public double calcularPagamento() {
        return valor - (valor * DESCONTO);
    }

    @Override
    public String emitirRecibo() {
        return "========== RECIBO ==========\n" +
               "Forma de Pagamento: Dinheiro\n" +
               "Valor Original:     R$" + String.format("%.2f", valor) + "\n" +
               "Desconto (10%):     -R$" + String.format("%.2f", valor * DESCONTO) + "\n" +
               "Valor Final:        R$" + String.format("%.2f", calcularPagamento()) + "\n" +
               "============================";
    }
}
