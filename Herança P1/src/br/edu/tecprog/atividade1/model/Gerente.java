package br.edu.tecprog.atividade1.model;

public class Gerente implements Funcionario {

    private String nome;
    private double salario;
    private String departamento;

    public Gerente(String nome, double salario, String departamento) {
        this.nome = nome;
        this.salario = salario;
        this.departamento = departamento;
    }

    @Override
    public void baterPonto() {
        System.out.println("[Gerente] " + nome + " bateu o ponto.");
    }

    @Override
    public void apresentar() {
        System.out.println("Sou " + nome + ", Gerente do departamento de " + departamento + ".");
    }

    @Override
    public double getSalario() {
        return salario;
    }

    public void fecharCaixa() {
        System.out.println("[Gerente] " + nome + " está fechando o caixa do departamento " + departamento + ".");
    }

    // Getters e Setters
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public void setSalario(double salario) {
        if (salario >= 0) this.salario = salario;
    }

    public String getDepartamento() { return departamento; }
    public void setDepartamento(String departamento) { this.departamento = departamento; }
}
