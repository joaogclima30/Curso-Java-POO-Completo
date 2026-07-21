package POO.Heranca.exercicioResolvido;

public class Employee {
    private String name;
    private Integer hours;
    private Double valeuPerHours;

    public Employee () {
    }

    public Employee(String name, Integer hours, Double valeuPerHours) {
        this.name = name;
        this.hours = hours;
        this.valeuPerHours = valeuPerHours;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getHours() {
        return hours;
    }

    public void setHours(Integer hours) {
        this.hours = hours;
    }

    public Double getValeuPerHours() {
        return valeuPerHours;
    }

    public void setValeuPerHours(Double valeuPerHours) {
        this.valeuPerHours = valeuPerHours;
    }

    public Double payment () {
        return valeuPerHours * hours;
    }

}
