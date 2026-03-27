public class main {

    public static void main(String[] args) {
        Pessoa pessoa = new Pessoa("Henrique José");
        PessoaJuridica pessoaJuridica = new PessoaJuridica(12345678000199L, "Senac SP");
        PessoaFisica pessoaFisica = new PessoaFisica(12345678910L, "Jorge Miguel");
        Funcionario funcionario = new Funcionario("Pedro afonso", 11111111108L, 1);

        System.out.println("Resultados:");
        System.out.println(pessoa.toString());
        System.out.println(pessoaJuridica.toString());
        System.out.println(pessoaFisica.toString());
        System.out.println(funcionario.toString());
    }

}
