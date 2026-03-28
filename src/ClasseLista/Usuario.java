package ClasseLista;

//Bibliotecas
import java.util.ArrayList;
import java.util.List;

public class Usuario {
    //Atrtibutos da classe Usuario
    private String nome;
    private String email;
    private static List<Usuario> usuarioLista = new ArrayList<>();

    //Construtor do usuario
    public Usuario(String nome, String email) {
        this.nome = nome;
        this.email = email;
    }

    //Construtor que serve para instanciar a classe no método menu por sobrecarga
    public Usuario() {
    }

    //Getter e setters do Nome Usuario
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    //Getters e setter Email
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    //Getters e Setters da Lista Usuario
    public static List<Usuario> getUsuarioLista() {
        return usuarioLista;
    }

    public static void setUsuarioLista(Usuario adicionarUsuario) {
        usuarioLista.add(adicionarUsuario);
    }

    //Metodo ToString do usuario
    @Override
    public String toString() {
        return "Usuario{" +
                "nome='" + nome + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
