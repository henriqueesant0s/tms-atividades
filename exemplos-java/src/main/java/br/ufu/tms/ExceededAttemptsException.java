package br.ufu.tms;

public class ExceededAttemptsException extends RuntimeException {
    public ExceededAttemptsException() {
        super("Limite de tentativas excedido; aguarde um minuto");
    }
}
