package br.edu.tecprog.atividade1.model;

public class Vendedor implements Funcionario {

    private String nome;
    private double salario;
    private double comissao;

    public Vendedor(String nome, double salario, double comissao) {
        this.nome = nome;
        this.salario = salario;
        this.comissao = comissao;
    }

    // Métodos da interface
    @Override
    public void baterPonto() {
        System.out.println("[Vendedor] " + nome + " bateu o ponto.");
    }

    @Override
    public void apresentar() {
        System.out.println("Sou " + nome + ", Vendedor. Minha comissão é de " + comissao + "%.");
    }

    @Override
    public double getSalario() {
        return salario;
    }

    // Método específico do Vendedor
    public void realizarVenda(double valorVenda) {
        double ganhoComissao = valorVenda * (comissao / 100);
        System.out.println("[Vendedor] " + nome + " realizou uma venda de R$" + valorVenda +
                ". Comissão gerada: R$" + ganhoComissao);
    }

    // Getters e Setters
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public void setSalario(double salario) {
        if (salario >= 0) this.salario = salario;
    }

    public double getComissao() { return comissao; }
    public void setComissao(double comissao) {
        if (comissao >= 0) this.comissao = comissao;
    }
}
