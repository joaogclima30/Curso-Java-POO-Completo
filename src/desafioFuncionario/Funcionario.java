package desafioFuncionario;

public class Funcionario {
    private int id;
    private String nome;
    private double salario;
    public double porcent;

    public Funcionario(int id, String nome, double salario) {
        this.id = id;
        this.nome = nome;
        this.salario = salario;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public double getSalario() {
        return salario;
    }

    public String emitirDadosFuncionario() {

        return String.format("Id: %d ");
    }

    public double salarioAumentado (double porcent) {
        return ((porcent/100) * salario) + salario;
    }

    public String emitirListasFuncionarios(){
        return String.format("#Lista dos funcionarios: %d, %s, %f", id, nome, salario);
    }

}
