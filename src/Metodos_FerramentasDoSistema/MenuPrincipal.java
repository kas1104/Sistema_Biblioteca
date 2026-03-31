package Metodos_FerramentasDoSistema;

//Conexão com as demais classes
import ClasseLista.*;

import static Metodos_FerramentasDoSistema.Cadastrar_Usuario.menuUsuario;
import static Metodos_FerramentasDoSistema.MetodosDoSistema.menuBiblioteca;
import static Metodos_FerramentasDoSistema.Metodos_reservaLivros.menuEmprestimos;

//Bibliotecas
import java.util.Scanner;


public class MenuPrincipal {

    //Função que possui o menu principal
    public static void menuPrincipal(Scanner sc, ReservasDisponiveis reservasDisponiveisObjeto,
                                     ReservasEmprestimo reservaEmprestimoObjeto, Livro livroObjeto, Usuario usuarioObjeto, HistoricoEmprestimo historicoObjeto) {

        do {

            //Estrutura de tratamento que receberá os possiveis erros
            try {
                //Titulo
                System.out.println("*********************************MENU PRINCIPAL*********************************");

                //Mensagem que mostra ao usuario as ferramentas escolhidas pelo usuario
                System.out.println("QUAL OPERAÇÃO QUE DESEJA REALIZAR: " +
                        "\n1-Menu Biblioteca" +
                        "\n2-Menu de Emprestimos" +
                        "\n3-Menu de Usuarios");
                int decidir = sc.nextInt();

                //Estrutura Condicional que retorna as ferramentas de escolhidas pelo usuario
                switch (decidir) {

                    //Metodo que puxa o menu de Biblioteca
                    case 1:
                        menuBiblioteca(sc, livroObjeto, usuarioObjeto, reservasDisponiveisObjeto, reservaEmprestimoObjeto, historicoObjeto);
                        break;

                    //Metodo que puxa o menu de Emprestimos
                    case 2:
                        menuEmprestimos(sc, reservasDisponiveisObjeto, reservaEmprestimoObjeto, livroObjeto, usuarioObjeto, historicoObjeto);
                        break;

                    //Metodo que puxa o menu de Usuarios
                    case 3:
                        menuUsuario(sc, usuarioObjeto, livroObjeto, reservasDisponiveisObjeto, reservaEmprestimoObjeto, historicoObjeto);
                        break;
                }
            }
            //Catch que retorna a mensagem do erro exato que ocorreu
            catch (Exception excecaoLivro) {
                System.out.println("Digite um valor valido!!" + excecaoLivro.getMessage());

                //Parâmetro que limpa o buffer da memória
                sc.nextLine();
            }


        }while(true);
    }

}
