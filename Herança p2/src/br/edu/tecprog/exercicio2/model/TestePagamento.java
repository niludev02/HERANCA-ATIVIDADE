package br.edu.tecprog.exercicio2.model;

public class TestePagamento {
    public static void main(String[] args) {

        double valorCompra = 100.00;

        System.out.println("Simulando pagamento de R$" + String.format("%.2f", valorCompra) + "\n");

        // Pagamento com Cartão
        Pagamento cartao = new PagamentoCartao(valorCompra);
        System.out.println(cartao.emitirRecibo());

        System.out.println();

        // Pagamento com Dinheiro
        Pagamento dinheiro = new PagamentoDinheiro(valorCompra);
        System.out.println(dinheiro.emitirRecibo());
    }
}
