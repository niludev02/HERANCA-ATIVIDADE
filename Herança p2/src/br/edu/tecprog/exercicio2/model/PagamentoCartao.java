package br.edu.tecprog.exercicio2.model;

public class PagamentoCartao implements Pagamento {

    private double valor;
    private static final double TAXA = 0.05; // 5%

    public PagamentoCartao(double valor) {
        this.valor = valor;
    }

    @Override
    public double calcularPagamento() {
        return valor + (valor * TAXA);
    }

    @Override
    public String emitirRecibo() {
        return "========== RECIBO ==========\n" +
               "Forma de Pagamento: Cartão\n" +
               "Valor Original:     R$" + String.format("%.2f", valor) + "\n" +
               "Taxa (5%):          R$" + String.format("%.2f", valor * TAXA) + "\n" +
               "Valor Final:        R$" + String.format("%.2f", calcularPagamento()) + "\n" +
               "============================";
    }
}
