//Bibliotecas
import java.time.LocalDate;
import java.util.Scanner;

//Conexão com as classes entidades
import static Metodos_FerramentasDoSistema.MetodosDoSistema.menu;
import ClasseLista.Livro;

public class InterfacePrincipal {

    //Função principal
    public static void main(String... args) throws Exception{
        //Objetos instanciados de outras classes
        Scanner sc = new Scanner(System.in);
        Livro livroObjeto = new Livro();

        //Valores de Teste
        LocalDate dataTeste1 = LocalDate.of(2004,11,9);
        LocalDate dataTeste2 = LocalDate.of(2025,2,18);

        Livro teste1 = new Livro("Ladrão de Raios", "Jucelino", dataTeste1);
        Livro teste2 = new Livro("Pocoio", "larry", dataTeste2);

        livroObjeto.setListaLivros(teste1);
        livroObjeto.setListaLivros(teste2);
        //Teste acaba aqui

        //Metodo que puxa o menu do sistema
        menu(sc, livroObjeto);

        //Parametro que fecha o Scanner impedindo vazamento de memoria
        sc.close();
    }
}
