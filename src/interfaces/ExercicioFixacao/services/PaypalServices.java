package interfaces.ExercicioFixacao.services;

public class PaypalServices implements OnlinePaymentService {

    private static final double FEE_PERCENTAGE = 0.02;
	private static final double MONTHLY_INTEREST = 0.01;

    @Override
    public Double paymantFee(Double amount){
        return amount * FEE_PERCENTAGE;
    }

    @Override
    //Juros
    public Double interest (Double amount, Integer months) {
        return amount * MONTHLY_INTEREST * months ; 
    }

}
