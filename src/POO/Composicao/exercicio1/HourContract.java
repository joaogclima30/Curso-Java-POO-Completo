package POO.Composicao.exercicio1;

import java.time.LocalDate;
import java.util.Date;

public class HourContract {
    private double valuePerHour;
    private Integer hours;
    private LocalDate date;

    public HourContract(Date date, Double valuePerHour, Integer hours) {
        this.valuePerHour = valuePerHour;
        this.hours = hours;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public double getValuePerHour() {
        return valuePerHour;
    }

    public void setValuePerHour(double valuePerHour) {
        this.valuePerHour = valuePerHour;
    }

    public Integer getHours() {
        return hours;
    }

    public void setHours(Integer hours) {
        this.hours = hours;
    }

    public double totalValue() {
        return valuePerHour * hours;
    }

}
