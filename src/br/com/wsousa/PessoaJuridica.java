package br.com.wsousa;

public class PessoaJuridica extends Pessoa {

    String cnpj;

    public PessoaJuridica(String nome, String cnpj) {
        super(nome);
        this.cnpj = cnpj;
    }

    @Override
    public void mostrarDocumento() {
        System.out.println("CNPJ: " + cnpj);
    }
}
