package desafioBANCO;

public class banco {
    private int numeroConta;
    public String nomeTitular;
    public double depositoInicial;
    public double deposito;
    public double saque;
    public   double saldo;

    //Quando n ha deposito inicial na conta
    public banco (int numeroConta, String nomeTitular) {
        this.numeroConta = numeroConta;
        this.nomeTitular= nomeTitular;
        depositoInicial = 0.0;
    }

    //Quando o cliente deposita inicalmente
    public banco(int numeroConta, String nomeTitular, double deposit ) {
        this.numeroConta = numeroConta;
        this.nomeTitular = nomeTitular;
        this.depositoInicial = deposit;
    }

    public int getNumeroConta() {
        return numeroConta;
    }

    public double deposito() {
        saldo =depositoInicial += deposito;
        return saldo;
    }

    public double saque () {
        saldo = depositoInicial -= saque;
        return saldo;
    }

    public String emitirDadosConta () {
        return String.format("Conta %d, Usuario: %s, Saldo %f ", numeroConta, nomeTitular, depositoInicial);
    }

    public String emitirDeposito () {
        return String.format("Conta %d, Usuario: %s, Saldo %f ", numeroConta, nomeTitular, deposito());
    }

    public String emitirSaque () {
        return String.format("Conta %d, Usuario: %s, Saldo %f ", numeroConta, nomeTitular, saque());
    }

}
