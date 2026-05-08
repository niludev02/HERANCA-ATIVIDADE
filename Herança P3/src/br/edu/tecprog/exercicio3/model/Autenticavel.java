package br.edu.tecprog.exercicio3.model;

public interface Autenticavel {
    boolean login(String usuario, String senha);
    void logout();
}
