package br.edu.tecprog.atividade1.model;

public class Faxineiro implements Funcionario {

    private String nome;
    private double salario;
    private String turno;

    public Faxineiro(String nome, double salario, String turno) {
        this.nome = nome;
        this.salario = salario;
        this.turno = turno;
    }

    // Métodos da interface
    @Override
    public void baterPonto() {
        System.out.println("[Faxineiro] " + nome + " bateu o ponto.");
    }

    @Override
    public void apresentar() {
        System.out.println("Sou " + nome + ", Faxineiro. Trabalho no turno " + turno + ".");
    }

    @Override
    public double getSalario() {
        return salario;
    }

    // Método específico do Faxineiro
    public void solicitarMaterial(String material) {
        System.out.println("[Faxineiro] " + nome + " está solicitando material: " + material);
    }

    // Getters e Setters
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public void setSalario(double salario) {
        if (salario >= 0) this.salario = salario;
    }

    public String getTurno() { return turno; }
    public void setTurno(String turno) { this.turno = turno; }
}
