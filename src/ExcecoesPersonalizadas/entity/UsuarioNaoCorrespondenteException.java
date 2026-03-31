package ExcecoesPersonalizadas.entity;

public class UsuarioNaoCorrespondenteException extends RuntimeException {
    public UsuarioNaoCorrespondenteException(String message) {
        super(message);
    }
}
