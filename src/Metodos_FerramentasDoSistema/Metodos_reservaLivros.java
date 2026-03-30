package Metodos_FerramentasDoSistema;

//Conexões com as classes entidades
import ClasseLista.Livro;
import ClasseLista.ReservasDisponiveis;
import ClasseLista.ReservasEmprestimo;
import ClasseLista.Usuario;
import ExcecoesPersonalizadas.entity.LivroIndisponivelExcepiton;

//Bibliotecas
import java.util.Scanner;

import static Metodos_FerramentasDoSistema.Cadastrar_Usuario.menuUsuario;
import static Metodos_FerramentasDoSistema.MetodosDoSistema.menuBiblioteca;

public class Metodos_reservaLivros {

    public static void menuEmprestimos(Scanner sc, ReservasDisponiveis reservaDisponivelObjeto,
                                                ReservasEmprestimo reservasEmprestimoObjeto, Livro livroObjeto, Usuario usuarioObjeto){

        //Quebra de linha
        System.out.println();

        do {
            System.out.println("---------------------MENU DE RESERVAS DE EMPRÉSTIMOS---------------------");
            System.out.println("QUAL OPERAÇÃO DESEJA REALIZAR: " +
                    "\n1-Realizar um emprestimo" +
                    "\n2-Exibir os livros Disponíveis para empréstimo" +
                    "\n3-Exibir os livros ja emprestados" +
                    "\n4-Exibir Histórico de Livros emprestados" +
                    "\n5-Ir para o menu da biblioteca" +
                    "\n6-Ir para o menu de cadastro de sistema" +
                    "\n7-Sair do sistema");
            int decidir = sc.nextInt();

            //Estrutura de Condição que exibe o método escolhido pelo usuario
            switch(decidir){

                //Metodo que puxa a função de realizar um empréstimo
                case 1:
                    cadastrarReservar(sc,livroObjeto, usuarioObjeto, reservaDisponivelObjeto, reservasEmprestimoObjeto);
                    break;

                //Metodo que puxa a função de exibir os livros disponíveis para empréstimo
                case 2:
                    exibirLivrosDisponives(reservaDisponivelObjeto);
                    break;

                //Metodo que puxa a função de exibir os livros já emprestados
                case 3:
                    break;

                //Metodo que puxa a função de exibir o histórico de livros emprestados
                case 4:
                    break;

                //Metodo que puxa o menu da biblioteca
                case 5:
                    menuBiblioteca(sc, livroObjeto, usuarioObjeto, reservaDisponivelObjeto, reservasEmprestimoObjeto);
                    break;

                //Metodo que puxa o menu de cadastro de usuario
                case 6:
                    menuUsuario(sc, usuarioObjeto, livroObjeto, reservaDisponivelObjeto, reservasEmprestimoObjeto);
                    break;

                    //Parâmetro que encerra o sistema
                case 7:
                    System.exit(0);
                     break;

                    //Metodo que exibe uma mensagem caso haja algum valor digitado de forma incorreta
                default:
                    System.out.println("Digite um valor valido!!!");
                    break;
            }

        }while(true);
    }

    public static void cadastrarReservar(Scanner sc, Livro livroObjeto, Usuario usuarioObjeto, ReservasDisponiveis reservasObjetoD, ReservasEmprestimo reservasEmprestimoObjeto){

        //Quebra de linha
        System.out.println();

        //Titulo
        System.out.println("---------------------CADASTRAR RESERVA---------------------");

        //Estrutura de repetição que exibe os livros para fazer cadastro de reserva
        System.out.println("Livros disponíveis para reserva: ");
        for(ReservasDisponiveis exibirDisponiveis : reservasObjetoD.getLivrosDisponiveis()){
            System.out.println(exibirDisponiveis);
        }

        for(int x = 0; x < reservasEmprestimoObjeto.getReservaEmprestado().size(); x++){

            String estadoEmprestimo = "EMPRESTADO";

            System.out.println("Digite o titulo do livro que será emprestado: ");
            String tituloEmprestado = sc.nextLine();

            System.out.println("Digite o email do usuário que irá alugar o livro: ");
            String emailEmprestar = sc.nextLine();

            //Metodo Funcional que verifica o usuario que está alugando o livro
            Usuario usuarioEmprestar = usuarioObjeto.getUsuarioLista().stream();

            reservasObjetoD.getLivrosDisponiveis().stream()
                    .filter(livrosDisponivel -> livrosDisponivel.getTituloDisponivel().getTitulo().equalsIgnoreCase(tituloEmprestado)
                            && (usuarioObjeto.getEmail().equalsIgnoreCase(emailEmprestar)))
                    .findFirst()
                    .ifPresentOrElse(livroVerificar -> {
                        System.out.println("Aluguel realizado com sucesso!!");
                        reservasEmprestimoObjeto.setTituloReserva(new ReservasEmprestimo(estadoEmprestimo, livroObjeto.getTitulo(), usuarioObjeto.getUsuarioLista().));
                    },
                            () -> {
                        throw new LivroIndisponivelExcepiton("Livro não está disponível para empréstimo!!!!");
                    }
                    );



        }

    }

    //Função de exibir os livros disponiveis
    public static void exibirLivrosDisponives(ReservasDisponiveis reservasObjetoD){

        //Quebra de linha
        System.out.println();

        //Titulo
        System.out.println("------------------------------LIVROS DISPONIVEIS------------------------------");

        //Estrutura de repetição que exibe todos os livros disponiveis
        for(ReservasDisponiveis exibirDisponiveis : reservasObjetoD.getLivrosDisponiveis()){
            System.out.println(exibirDisponiveis);
        }

    }


    public static void exibirLivrosEmprestimo(ReservasEmprestimo reservasEmprestimoObjeto){

        //Quebra de linha
        System.out.println();

        //Titulo
        System.out.println("------------------------------LIVROS EMPRESTADOS------------------------------");

        //Estrutura de repetição que exibe os livros emprestados
        for(ReservasEmprestimo exibirEmprestimo : reservasEmprestimoObjeto.getReservaEmprestado()){
            System.out.println(exibirEmprestimo);
        }
    }
}
