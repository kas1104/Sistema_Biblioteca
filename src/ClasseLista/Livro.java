package ClasseLista;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Livro implements Comparable<Livro>, Serializable {
    private static final long VersãoArquivo = 1L;
    private String titulo;
    private String autor;
    private LocalDate anoDePublicacao;
    private List<Livro> listaLivros = new ArrayList<>();

    //Construtor que recebe os valores digitados pelo usuario
    public Livro(String titulo, String autor, LocalDate anoDePublicacao) {
        this.titulo = titulo;
        this.autor = autor;
        this.anoDePublicacao = anoDePublicacao;

    }

    //Construtor que instancia a classe livro por sobrecarga
    public Livro(){
    }

    //Getter e Setter Titulos
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    //Getter e Setter Autor
    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    //Getter e Setter Ano de publicação
    public LocalDate getAnoDePublicacao() {
        return anoDePublicacao;
    }

    public void setAnoDePublicacao(LocalDate anoDePublicacao) {
        this.anoDePublicacao = anoDePublicacao;
    }


    //Getter e Setter lista de Livros
    public List<Livro> getListaLivros() {
        return listaLivros;
    }

    public void setListaLivros(Livro livroNovo) {
        listaLivros.add(livroNovo);
    }

    //Metodo compareTo usado para instruir a maquina a como organizar os elementos dentro da List
    @Override
    public int compareTo(Livro titutoComparar){
        //Estrutura de Condição caso não haja nenhum valor dentro da List será retornado 0
        if(this.titulo == null || titutoComparar.getTitulo() == null){
            return 0;
        }
        //Caso haja valores dentro da lista é retornado de forma ordenada
            return this.titulo.compareTo(titutoComparar.getTitulo());
    }

    //Metodo ToString para exibir os valores dentro da Lista
    @Override
    public String toString() {
        return "Livro: {" +
                "titulo: " + titulo +
                "|| autor: " + autor +
                "|| Ano De Publicacao: " + anoDePublicacao +
                "}";
    }


}
