package POO.Heranca.Exercicio2;

public abstract class Account {

    private Integer number;
    private String holder;
    protected double saldo;

    public Account() {
    }

    public Account(Integer number, String holder, double saldo) {
        this.number = number;
        this.holder = holder;
        this.saldo = saldo;
    }

    public Integer getNumber() {
        return number;
    }

    public void setNumber(Integer number) {
        this.number = number;
    }

    public String getHolder() {
        return holder;
    }

    public void setHolder(String holder) {
        this.holder = holder;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    //Saque
    public void withDraw (double amount) {
        saldo -= amount + 5.0;
    }

    //deposito
    public void deposit (double amount) {
        saldo += amount;
    }

}
