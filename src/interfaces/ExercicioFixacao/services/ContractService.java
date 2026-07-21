package interfaces.ExercicioFixacao.services;

import java.time.LocalDate;

import interfaces.ExercicioFixacao.entities.contract;
import interfaces.ExercicioFixacao.entities.installment;

public class ContractService {

    private OnlinePaymentService onlinePaymentService;

    public ContractService(OnlinePaymentService onlinePaymentService) {
		this.onlinePaymentService = onlinePaymentService;
	}

    public void processContract(contract contract, int months) {
		double basicQuota = contract.getTotaValue() / months;
        for (int i = 1; i <= months; i++) {
            LocalDate dueDate = contract.getDate().plusMonths(i);
            double interest = onlinePaymentService.interest(basicQuota, i);
            double fee = onlinePaymentService.paymantFee(basicQuota + interest);
            double quota = basicQuota + interest + fee;
            contract.getInstallments().add(new installment(dueDate, quota));
        }
	}


}
