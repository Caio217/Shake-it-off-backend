package shakeItOff;

public class ShakeItOffException extends RuntimeException {

	public ShakeItOffException(String mensagem) {
		super(mensagem);
	}
	public ShakeItOffException() {
		super("Erro inesperado");
	}
	
}
