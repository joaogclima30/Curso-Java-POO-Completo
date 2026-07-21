package interfaces.ExercicioFixacao.services;

public interface OnlinePaymentService {

    public Double paymantFee(Double amount);

    public Double interest (Double amount, Integer months);

}
