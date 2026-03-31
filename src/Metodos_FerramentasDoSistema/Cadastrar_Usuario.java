package Metodos_FerramentasDoSistema;

//Conexões com as classes entidades
import ClasseLista.*;
import GeradorArquivosDat.UsuarioDat;

//Bilbiotecas
import java.io.Serializable;
import java.util.Scanner;

import static Metodos_FerramentasDoSistema.MenuPrincipal.menuPrincipal;
import static Metodos_FerramentasDoSistema.MetodosDoSistema.menuBiblioteca;
import static Metodos_FerramentasDoSistema.Metodos_reservaLivros.menuEmprestimos;

//Classe que possui as funções de adicionar um novo usuario
public class Cadastrar_Usuario implements Serializable {

     //Função que exibe um menu para as ferramentas do sistema do usuario
    public static void menuUsuario(Scanner sc, Usuario usuarioObjeto, Livro livroObjeto, ReservasDisponiveis reservaDisponiveisObjeto,
                                   ReservasEmprestimo reservasEmprestimoObjeto, HistoricoEmprestimo historicoObjeto) throws Exception {

        //Estrutura de repetição que retorna sempre a tela do sistema de usuarios
        do {

            //Titulo
            System.out.println("******************************SISTEMA DOS USUÁRIOS******************************");

            //Mensagem que pergunta ao usuario qual operação ele deseja realizar
            System.out.println("QUAL OPERAÇÃO DESEJA REALIZAR:" +
                    "\n1-Cadastrar novo Usuário" +
                    "\n2-Listar os Usuários" +
                    "\n3-Buscar Usuário" +
                    "\n4-Remover Usuário da Lista" +
                    "\n5-Ir para o menu Principal" +
                    "\n6-Sair do sistema");
            int decidir = sc.nextInt();

            switch (decidir) {

                //Metodo que puxa a função de cadastrar um usuario na lista
                case 1:
                    cadastrarUsuario(sc, usuarioObjeto);
                    break;

                //Metodo que puxa a função de exibir a lista de usuarios
                case 2:
                    exibirUsuarios(usuarioObjeto);
                    break;

                //Metodo que puxa a função de buscar um usuario especifico na lista
                case 3:
                    buscarUsuario(sc, usuarioObjeto);
                    break;

                //Metodo que puxa a função de remover um usuario da lista
                case 4:
                    removerUsuario(sc, usuarioObjeto);
                    break;

                //Metodo que puxa o menu Principal
                case 5:
                    menuPrincipal(sc, reservaDisponiveisObjeto,reservasEmprestimoObjeto, livroObjeto, usuarioObjeto, historicoObjeto);
                    break;

                //Parâmetro que encerrar o sistema
                case 6:
                    System.exit(0);
                    break;

                //Caso digite um valor invalido ele retornara essa mensagem
                default:
                    System.out.println("Digite um valor valido!!");
                    break;
            }
        }while(true);
    }


    //Função que cadastra um novo usuario a lista
    public static void cadastrarUsuario(Scanner sc, Usuario usuarioObjeto){

        //Quebra de linha
        System.out.println();

        //Titulo
        System.out.println("---------------------CADASTRO DE LIVROS---------------------");

        //Parâmetro que limpa o buffer da memória
        sc.nextLine();

        for(int x = 0; x < usuarioObjeto.getUsuarioLista().size() + 1; x++){

            //Mensagem perguntando o nome completo do usuario
            System.out.println("Digite o nome do Usuario: ");
            String nomeUsuario = sc.nextLine();

            //Mensagem perguntando o email do usuario
            System.out.println("Digite o email do usuario: ");
            String emailUsuario = sc.nextLine();

            //Metodo que adiciona o usuario a lista
            usuarioObjeto.setUsuarioLista(new Usuario(nomeUsuario, emailUsuario));

            //Metodo que adiciona um novo usuario ao arquivo .dat Usuarios
            UsuarioDat.salvarUsuarios(usuarioObjeto.getUsuarioLista());

            //Mensagem que afirma que o usuario foi cadastrado com sucesso
            System.out.println("O Usuário: " + usuarioObjeto.getUsuarioLista().getLast() + ", foi cadastrado com sucesso!!");

            //Quebra de linha
            System.out.println();

            //Parametro break para retorna ao menu dos Usuarios quando o usuario for adicionado
            break;
        }

    }

    //Função que exibe os usuarios
    public static void exibirUsuarios(Usuario usuarioObjeto){

        //Quebra de linha
        System.out.println();

        //Titulo
        System.out.println("****************USUÁRIOS CADASTRADOS NO SISTEMA****************");

        //Estrutura de repetição que exibe os usuario cadastrados de forma organizada
        for(Usuario exibirUsuario : usuarioObjeto.getUsuarioLista()){
                System.out.println(exibirUsuario);

        }

        //Quebra de Linha
        System.out.println();
    }

    //Função que remove um usuario da Lista
    public static void removerUsuario(Scanner sc, Usuario usuarioObjeto){

        //Quebra de linha
        System.out.println();

        //Titulo
        System.out.println("------------------------EXCLUIR USUÁRIO------------------------");

        //Estrutura de repetição que exibe os usuario de forma organizada
        for(Usuario exibir : usuarioObjeto.getUsuarioLista()){
            System.out.println(exibir);
        }


        //Quebra de linha
        System.out.println();

        //Parametro que limpa o buffer da memória
        sc.nextLine();

        //Mensagem que pergunta o email do usuario
        System.out.println("Digite o email do usuario: ");
        String emailExcluir = sc.nextLine();

        //Metodo Funcional que realiza a busca do email do usuario que deseja achar
        usuarioObjeto.getUsuarioLista().stream()
                //Parametro que realizar um filtro na busca pelo email que deseja achar
                .filter(procuraUsuario -> procuraUsuario.getEmail().equalsIgnoreCase(emailExcluir))
                //O primeiro que encontrar será retornado
                .findFirst()
                //Parametro condicional
                .ifPresentOrElse(
                        //Caso seja encontrado o usuario ele será excluido da lista e será exibido uma mensagem de que ele foi excluido
                    excluirUsuario -> {
                        excluirUsuario.getUsuarioLista().remove(excluirUsuario);
                        System.out.println("Usuário: " + excluirUsuario + ", foi excluído!!");
                    },
                        //senão ele exibirá uma mensagem de que não foi encontrado o usuario
                        () -> System.out.println("Usuário não encontrado!!")
                );

        //Quebra de linha
        System.out.println();
    }

    //Função que busca um usuario específico
    public static void buscarUsuario(Scanner sc, Usuario usuarioObjeto){

        //Quebra de Linha
        System.out.println();

        //Titulo
        System.out.println("-------------------------BUSCAR USUÁRIO-------------------------");

        //Parametro que limpa o buffer da memória
        sc.nextLine();

        //Mensagem que pergunta o email do usuario
        System.out.println("Digite o email do usuario: ");
        String emailExcluir = sc.nextLine();

        //Metodo Funcional que realiza a busca do email do usuario que deseja achar
        usuarioObjeto.getUsuarioLista().stream()
                //Parametro que realizar um filtro na busca pelo email que deseja achar
                .filter(procuraUsuario -> procuraUsuario.getEmail().equalsIgnoreCase(emailExcluir))
                //O primeiro que encontrar será retornado
                .findFirst()
                //Parametro condicional
                .ifPresentOrElse(
                        //Caso seja encontrado o usuario ele será exibido na caixa de mensagem
                        exibirUsuario -> {
                            System.out.println("Usuário encontrado: " + exibirUsuario);
                        },
                        //senão ele exibirá uma mensagem de que não foi encontrado o usuario
                        () -> System.out.println("Usuário não encontrado!!")
                );

        //Quebra de linha
        System.out.println();
    }

}
