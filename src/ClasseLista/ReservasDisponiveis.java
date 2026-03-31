package ClasseLista;

import java.util.ArrayList;
import java.util.List;

public class ReservasDisponiveis {
    //Atributos da classe
    private String estado;
    private Livro tituloDisponivel;
    private static final List<ReservasDisponiveis> ListalivrosDisponiveis = new ArrayList<>();

    //Construtor que recebe os valores digitados pelo usuario
    public ReservasDisponiveis(String estado, Livro tituloDisponivel) {
        this.estado = estado;
        this.tituloDisponivel = tituloDisponivel;
    }

    //Construtor utilizado para instanciar a classe por sobrecarga
    public ReservasDisponiveis() {
    }

    //Getter e setter do Estado em que o livro se encontra
    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    //Getter e setter do Titulo do livro
    public Livro getTituloDisponivel() {
        return tituloDisponivel;
    }

    public void setTituloDisponivel(Livro tituloDisponivel) {
        this.tituloDisponivel = tituloDisponivel;
    }

    //Getter e Setter da lista dos livros disponiveis
    public List<ReservasDisponiveis> getLivrosDisponiveis() {
        return ListalivrosDisponiveis;
    }

    public void setLivrosDisponiveis(ReservasDisponiveis reservaDisponivelObjeto) {
        ListalivrosDisponiveis.add(reservaDisponivelObjeto);
    }

    //Metodo ToString para exibir os valores dentro da lista
    @Override
    public String toString() {
        return  tituloDisponivel + " {" + estado + "}";
    }
}
