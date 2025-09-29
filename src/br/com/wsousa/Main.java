package br.com.wsousa;

public class Main {
    public static void main(String[] args) {

        PessoaFisica pf = new PessoaFisica("Wallace Sousa", "149.241.337-28");
        pf.exibirNome();
        pf.mostrarDocumento();

        System.out.println("---------------------");

        PessoaJuridica pj = new PessoaJuridica("XPTO COMÉRCIOS", "12.345.678/0001-99");
        pj.exibirNome();
        pj.mostrarDocumento();
    }
}
