package br.com.wsousa;

abstract class Pessoa {

    String nome;

    public Pessoa(String nome) {
        this.nome = nome;
    }

    public void exibirNome () {
        System.out.println("Nome: " + nome);
    }

    public abstract void mostrarDocumento();

}
