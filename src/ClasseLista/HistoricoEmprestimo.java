package ClasseLista;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class HistoricoEmprestimo implements Serializable {

    //Atributos da classe Histórico empréstimo
    private String tituloReserva;
    private Usuario usuario;
    LocalDateTime dataDeEmprestimo;
    private static List<HistoricoEmprestimo> ListaHistoricoReservas = new ArrayList<>();

    //Construtor que instancia os valores da lista
    public HistoricoEmprestimo(String tituloReserva, Usuario usuario, LocalDateTime dataDeEmprestimo) {
        this.tituloReserva = tituloReserva;
        this.usuario = usuario;
        this.dataDeEmprestimo = dataDeEmprestimo;
    }

    //Construtor que instancia a classe por sobrecarga
    public HistoricoEmprestimo() {
    }

    //Getter e Setter do Titulo
    public String getTituloReserva() {
        return tituloReserva;
    }

    public void setTituloReserva(String tituloReserva) {
        this.tituloReserva = tituloReserva;
    }

    //Getter e setter dos Usuarios
    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    //Getter e Setter data do emprestimo
    public LocalDateTime getDataDeEmprestimo() {
        return dataDeEmprestimo;
    }

    public void setDataDeEmprestimo(LocalDateTime dataDeEmprestimo) {
        this.dataDeEmprestimo = dataDeEmprestimo;
    }

    //Getter e Setter da Lista do histórico
    public List<HistoricoEmprestimo> getListaHistoricoReservas() {
        return ListaHistoricoReservas;
    }

    public void setListaHistoricoReservas(HistoricoEmprestimo historicoReservas) {
        ListaHistoricoReservas.add(historicoReservas);
    }

    @Override
    public String toString() {
        return "[Titulo: " + tituloReserva +
                "] || [Usuário: " + usuario + "] " + "Data de Empréstimo: " + " [" + dataDeEmprestimo + "]";
    }
}
