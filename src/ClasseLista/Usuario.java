package ClasseLista;

//Bibliotecas
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Usuario implements Serializable {
    //Atributos da classe Usuario
    private java.lang.String nome;
    private java.lang.String email;
    private static List<Usuario> usuarioLista = new ArrayList<>();

    //Construtor do usuario
    public Usuario(java.lang.String nome, java.lang.String email) {
        this.nome = nome;
        this.email = email;
    }

    //Construtor que serve para instanciar a classe no método menu por sobrecarga
    public Usuario() {
    }

    //Getter e setters do Nome Usuario
    public java.lang.String getNome() {
        return nome;
    }

    public void setNome(java.lang.String nome) {
        this.nome = nome;
    }

    //Getters e setter Email
    public java.lang.String getEmail() {
        return email;
    }

    public void setEmail(java.lang.String email) {
        this.email = email;
    }

    //Getters e Setters da Lista Usuario
    public List<Usuario> getUsuarioLista() {
        return usuarioLista;
    }

    public void setUsuarioLista(Usuario adicionarUsuario) {
        usuarioLista.add(adicionarUsuario);
    }

    //Método ToString do usuario
    @Override
    public java.lang.String toString() {
        return "nome: " + nome +
                "|| email: " + email;
    }
}
