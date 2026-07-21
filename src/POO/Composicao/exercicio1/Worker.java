package POO.Composicao.exercicio1;

import java.util.ArrayList;
import java.util.List;

public class Worker {

    private String name;
    private double baseSalary;

    private Departament departament;
    private List<HourContract> contracts = new ArrayList<>();

    public Worker(String name, double baseSalary, Departament departament) {
        this.name = name;
        this.baseSalary = baseSalary;
        this.departament = departament;
    }

    public Worker(List<HourContract> contracts) {
        this.contracts = contracts;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public void setBaseSalary(double baseSalary) {
        this.baseSalary = baseSalary;
    }

    public Departament getDepartament() {
        return departament;
    }

    public void setDepartament(Departament departament) {
        this.departament = departament;
    }

    public List<HourContract> getContracts() {
        return contracts;
    }

    public void setContracts(List<HourContract> contracts) {
        this.contracts = contracts;
    }

    public void AddContract (HourContract contract) {
        contracts.add(contract);
    }

    public void RemoveContract (HourContract contract) {
        contracts.remove(contract);
    }

    public double income(int year, int month) {
        double sum = baseSalary;
        for (HourContract c : contracts) {
            if (year == c.getDate().getYear() && month == c.getDate().getMonthValue()) {
                sum += c.totalValue();
            }
        }
        return sum;
    }

}
