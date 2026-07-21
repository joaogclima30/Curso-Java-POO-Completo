package POO.Heranca.Exercicio2;

public final class SavingsAccount extends Account {

    private Double interestRate;

    public SavingsAccount () {
    }

    public SavingsAccount(Integer number, String holder, double saldo, double interestRate) {
        super(number, holder, saldo);
        this.interestRate = interestRate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public void updateBalance () {
        saldo += saldo * interestRate;
    }

    @Override
    //Saque
    public final void withDraw (double amount) {
        saldo -= amount;
    }
}
