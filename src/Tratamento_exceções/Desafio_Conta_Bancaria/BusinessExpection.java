package Tratamento_exceções.Desafio_Conta_Bancaria;

class BusinessException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public BusinessException(String msg) {
        super(msg);
    }
}
