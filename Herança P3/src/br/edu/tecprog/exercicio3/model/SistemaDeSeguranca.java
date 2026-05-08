package br.edu.tecprog.exercicio3.model;

public class SistemaDeSeguranca implements Autenticavel {

    private static final String USUARIO_CORRETO = "admin";
    private static final String SENHA_CORRETA = "1234";

    private boolean autenticado;
    private String usuarioLogado;

    public SistemaDeSeguranca() {
        this.autenticado = false;
        this.usuarioLogado = null;
    }

    @Override
    public boolean login(String usuario, String senha) {
        if (USUARIO_CORRETO.equals(usuario) && SENHA_CORRETA.equals(senha)) {
            autenticado = true;
            usuarioLogado = usuario;
            System.out.println("Login bem-sucedido! Bem-vindo, " + usuarioLogado + "!");
            return true;
        } else {
            System.out.println("Usuário ou senha incorretos. Tente novamente.");
            return false;
        }
    }

    @Override
    public void logout() {
        if (autenticado) {
            System.out.println("Até logo, " + usuarioLogado + "! Logout realizado com sucesso.");
            autenticado = false;
            usuarioLogado = null;
        } else {
            System.out.println("Nenhum usuário está logado.");
        }
    }

    public boolean isAutenticado() {
        return autenticado;
    }
}
