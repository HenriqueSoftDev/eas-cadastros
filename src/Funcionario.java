public class Funcionario extends PessoaFisica{

    private int matricula;

    public Funcionario(){}

    public Funcionario(String nome, long cpf, int matricula){
        super(cpf,nome);
        this.matricula = matricula;
    }

    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    @Override
    public String toString(){
        return super.toString() + "Matrícula Funcionário: " + matricula;
    }
}
