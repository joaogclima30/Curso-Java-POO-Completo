package introducao_java.entities;

public class Funcionario {
    public double salario_bruto;
    public String nome;
    public double taxa;
    public double porcentagem;
    public double salarioComAumento;
    public double aumento;

    public Funcionario(String nome, double salario_bruto, double taxa, double porcentagem) {
        this.salario_bruto = salario_bruto;
        this.nome = nome;
        this.taxa = taxa;
        this.porcentagem = porcentagem;
    }

    public double salarioLiquido (){
        return salario_bruto - taxa ;
    }

    public double aumentoSalario (){
        aumento = ((porcentagem/100) * salarioLiquido ());
        return salarioComAumento = aumento + salarioLiquido();
    }

}
