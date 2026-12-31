package br.devcadim.ecommerce_api.exception;

public class InvalidCredentialsException extends RuntimeException {
    public InvalidCredentialsException() {
      super("Email or password invalid");
    }

    public InvalidCredentialsException(String message) {
        super(message);
    }


}
