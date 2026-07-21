package desafioFuncionario;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class funcionarioTeste {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<Funcionario> funcionario = new ArrayList<Funcionario>();

        System.out.println("Quantidade de funcionarios que seram registrados: ");
        int n = sc.nextInt();


        for (int i = 0; i < n; i++) {
            System.out.println("Funcionario #" + (i+1));
            System.out.print("Id: ");
            int id = sc.nextInt();

            System.out.print("Nome: ");
            String nome = sc.next();

            System.out.print("Salario: ");
            double salario = sc.nextDouble();

            funcionario.add(new Funcionario(id, nome, salario));
        }

        System.out.println("Digite o ID do funcionario que ira receber aumento: ");
        int idAumento = sc.nextInt();

        Funcionario func = null;

        for (Funcionario f : funcionario) {
            if (f.getId() == idAumento) {
                func = f;
                break;
            }
        }

        System.out.println("Escreva a porcentagem de aumento: ");
        double porcent = sc.nextDouble();

        System.out.println(func.salarioAumentado(porcent));

        for (int i = 0; i < n; i++) {
            System.out.println(func.emitirListasFuncionarios());
        }

        sc.close();
    }
}
