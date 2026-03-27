package ExcecoesPersonalizadas.entity;

public class LivroIndisponivelExcepiton extends RuntimeException {
    public LivroIndisponivelExcepiton(String message) {
        super(message);
    }
}
