package ClasseLista;

//Bibliotecas
import java.util.ArrayList;
import java.util.List;

//Classe que possui os atributos e reservar um livro
public class ReservasEmprestimo {

    //Atributos da classe reservas
    private String estado;
    private String tituloReserva;
    private Usuario usuario;
    private static List<ReservasEmprestimo> ListarLivrosEmprestado = new ArrayList<>();

    //Constructor que irá receber os valores do tipo Reservas
    public ReservasEmprestimo(String estado , String tituloReserva, Usuario usuario) {
        this.estado = estado;
        this.tituloReserva = tituloReserva;
        this.usuario = usuario;
    }

    //Construtor que instancia a classe Reservas por sobrecarga
    public ReservasEmprestimo() {
    }

    //Getter e setter do titulo
    public String getTituloReserva() {
        return tituloReserva;
    }

    public void setTituloReserva(String tituloReserva) {
        this.tituloReserva = tituloReserva;
    }

    //Getter e setter do usuario
    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }


    //Getter e Setter da lista
    public List<ReservasEmprestimo> getReservaEmprestado() {
        return ListarLivrosEmprestado;
    }

    public void setReservasEmprestado(ReservasEmprestimo reservasObjetoEmprestado) {
        ListarLivrosEmprestado.add(reservasObjetoEmprestado);
    }

    @Override
    public String toString() {
        return  "[Titulo: " + tituloReserva +
                "] || [Usuário: " + usuario + "] -- {" + estado + "}";
    }
}
