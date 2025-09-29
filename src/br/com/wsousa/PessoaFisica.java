package br.com.wsousa;

public class PessoaFisica extends Pessoa {

    String cpf;

    public PessoaFisica(String nome, String cpf) {
        super(nome);
        this.cpf = cpf;
    }

    public void mostrarDocumento() {
        System.out.println("CPF: " + cpf);
    }
}
