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

        //Metodo que puxa o menu do sistema
        menuPrincipal(sc, reservasDisponiveisObjeto,reservaEmprestimoObjeto, livroObjeto, usuarioObjeto, historicoObjeto);

        //Parametro que fecha o Scanner impedindo vazamento de memoria
        sc.close();
    }

}
