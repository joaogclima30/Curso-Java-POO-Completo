package POO.Heranca.Exercicio2;

public final class BusinessAccount extends Account {

    private double loanlimite;

    public BusinessAccount () {
    }

    public BusinessAccount(Integer number, String holder, double saldo, double loanlimite) {
        super(number, holder, saldo);
        this.loanlimite = loanlimite;
    }

    public double getLoanlimite() {
        return loanlimite;
    }

    public void setLoanlimite(double loanlimite) {
        this.loanlimite = loanlimite;
    }

    @Override
    public final void withDraw(double amount) {
        super.withDraw(amount);
    }

    public void deposit (double amount) {
        super.deposit(amount);
    }

    public void loan(double amount) {
        saldo += loanlimite - 10.0;
    }
}
