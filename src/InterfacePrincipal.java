//Bibliotecas
import java.io.File;
import java.time.LocalDate;
import java.util.Scanner;

//Conexão com as classes entidades
import static Metodos_FerramentasDoSistema.MenuPrincipal.menuPrincipal;
import ClasseLista.*;
import GeradorArquivosDat.LivrosDat;
import GeradorArquivosDat.UsuarioDat;


public class InterfacePrincipal {

    //Função principal
    public static void main(String... args) throws Exception{
        //Objetos instanciados de outras classes
        Scanner sc = new Scanner(System.in);
        Livro livroObjeto = new Livro();
        Usuario usuarioObjeto = new Usuario();
        ReservasEmprestimo reservaEmprestimoObjeto = new ReservasEmprestimo();
        ReservasDisponiveis reservasDisponiveisObjeto = new ReservasDisponiveis();
        HistoricoEmprestimo historicoObjeto = new HistoricoEmprestimo();

        //Valores de Teste de livros
        LocalDate dataTeste1 = LocalDate.of(2004,11,9);
        LocalDate dataTeste2 = LocalDate.of(2025,2,18);
        LocalDate dataTeste3 = LocalDate.of(2018,2,24);

        Livro teste1 = new Livro("Ladrão de Raios", "Jucelino", dataTeste1);
        Livro teste2 = new Livro("Pocoio", "larry", dataTeste2);
        Livro teste3 = new Livro("Banana de Pijamas", "Janiele", dataTeste3);

        String estadoLivro = "LIVRE";

        livroObjeto.setListaLivros(teste1);
        livroObjeto.setListaLivros(teste2);
        livroObjeto.setListaLivros(teste3);

        //Teste para dizer se a lista de livros disponiveis está funcionando
        reservasDisponiveisObjeto.setLivrosDisponiveis(new ReservasDisponiveis(estadoLivro, teste1));
        reservasDisponiveisObjeto.setLivrosDisponiveis(new ReservasDisponiveis(estadoLivro, teste2));
        reservasDisponiveisObjeto.setLivrosDisponiveis(new ReservasDisponiveis(estadoLivro, teste3));

        //Teste livro acaba aqui

        //Teste Usuario
        Usuario usuarioTeste1 = new Usuario("Joao", "joao@gmail.com");
        Usuario usuarioTeste2 = new Usuario("Kallebe", "kallebe@gmail.com");

        usuarioObjeto.setUsuarioLista(usuarioTeste1);
        usuarioObjeto.setUsuarioLista(usuarioTeste2);
        //Teste usuario acaba aqui

        //Teste do arquivos dat para salvar os livros
        LivrosDat.salvarLivro(livroObjeto.getListaLivros());

        //Teste de arquivos dat para salvar os usuarios
        UsuarioDat.salvarUsuarios(usuarioObjeto.getUsuarioLista());

        //Metodo que puxa o menu do sistema
        menuPrincipal(sc, reservasDisponiveisObjeto,reservaEmprestimoObjeto, livroObjeto, usuarioObjeto, historicoObjeto);


        //Parametro que fecha o Scanner impedindo vazamento de memoria
        sc.close();
    }

}
