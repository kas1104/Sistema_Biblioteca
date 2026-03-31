package Metodos_FerramentasDoSistema;

//Conexões com as classes entidades
import ClasseLista.Livro;
import ClasseLista.ReservasDisponiveis;
import ClasseLista.ReservasEmprestimo;
import ClasseLista.Usuario;
import ClasseLista.HistoricoEmprestimo;
import ExcecoesPersonalizadas.entity.LivroIndisponivelExcepiton;
import GeradorArquivosDat.HistoricoEmprestimoDat;

import static Metodos_FerramentasDoSistema.MenuPrincipal.menuPrincipal;


//Bibliotecas
import java.time.LocalDateTime;
import java.util.Scanner;


public class Metodos_reservaLivros {

    //Função que exibe o menu das ferramentas de empréstimos
    public static void menuEmprestimos(Scanner sc, ReservasDisponiveis reservaDisponivelObjeto,
                                                ReservasEmprestimo reservasEmprestimoObjeto, Livro livroObjeto,
                                       Usuario usuarioObjeto, HistoricoEmprestimo historicoObjeto) throws Exception {

        //Quebra de linha
        System.out.println();

        do {
            //Mensagem que exibe as operações
            System.out.println("---------------------MENU DE RESERVAS DE EMPRÉSTIMOS---------------------");
            System.out.println("""
                    QUAL OPERAÇÃO DESEJA REALIZAR: \
                    
                    1-Realizar um empréstimo\
                    
                    2-Realizar Devolução\
                    
                    3-Exibir os livros Disponíveis para empréstimo\
                    
                    4-Exibir os livros ja emprestados\
                    
                    5-Exibir Histórico de Livros emprestados\
                    
                    6-Ir para o menu principal\
                    
                    7-Sair do sistema""");
            int decidir = sc.nextInt();

            //Estrutura de Condição que exibe o método escolhido pelo usuario
            switch(decidir){

                //Metodo que puxa a função de realizar um empréstimo
                case 1:
                    cadastrarReservar(sc,livroObjeto, usuarioObjeto, reservaDisponivelObjeto, reservasEmprestimoObjeto, historicoObjeto);
                    break;

                //Metodo que puxa a função de devolver o livro
                case 2:
                    devolverLivro(sc, reservasEmprestimoObjeto, reservaDisponivelObjeto, livroObjeto);
                    break;

                //Metodo que puxa a função de exibir os livros disponíveis para empréstimo
                case 3:
                    exibirLivrosDisponiveis(reservaDisponivelObjeto);
                    break;

                //Metodo que puxa a função de exibir os livros já emprestados
                case 4:
                    exibirLivrosEmprestimo(reservasEmprestimoObjeto);
                    break;

                //Metodo que puxa a função de exibir o histórico de livros emprestados
                case 5:
                    exibirHistorico(historicoObjeto);
                    break;

                //Metodo que exibe o menu principal do sistema
                case 6:
                    menuPrincipal(sc, reservaDisponivelObjeto, reservasEmprestimoObjeto, livroObjeto, usuarioObjeto, historicoObjeto);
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

    //Função de cadastrar uma novo aluguel
    public static void cadastrarReservar(Scanner sc, Livro livroObjeto, Usuario usuarioObjeto,
                                         ReservasDisponiveis reservasObjetoD, ReservasEmprestimo reservasEmprestimoObjeto, HistoricoEmprestimo historicoObjeto){

        //Quebra de linha
        System.out.println();

        //Titulo
        System.out.println("---------------------CADASTRAR RESERVA---------------------");

        //Estrutura de repetição que exibe os livros para fazer cadastro de reserva
        System.out.println("Livros disponíveis para aluguel: ");
        for(ReservasDisponiveis exibirDisponiveis : reservasObjetoD.getLivrosDisponiveis()){
            System.out.println(exibirDisponiveis);
        }

        //Variável que recebe a data e hora do sistema para salvar no historico
        LocalDateTime dataHistorico = LocalDateTime.now();

        //Quebra de linha
        System.out.println();

        //Parâmetro que limpa o ‘buffer’ da memória
        sc.nextLine();

        //Estrutura de repetição que adiciona um valor a lista de reservas
        for(int x = 0; x < reservasEmprestimoObjeto.getReservaEmprestado().size() + 1 ; x++){

            //Variável utilizada para afirmar a cada adição que o livro está sendo Alugado
            String estadoEmprestimo = "ALUGADO";

            //Mensagem que pergunta ao usuario qual livro ele deseja alugar
            System.out.println("Digite o titulo do livro que será emprestado: ");
            String tituloEmprestado = sc.nextLine();

            //Mensagem que pergunta ao usuario qual o email do cliente que irá alugar o livro
            System.out.println("Digite o email do usuário que irá alugar o livro: ");
            String emailEmprestar = sc.nextLine();


            //Metodo Funcional que verifica o usuario que está alugando o livro
             Usuario usuarioVerificar =  usuarioObjeto.getUsuarioLista().stream()
                     .filter(usuarioDisponivel -> usuarioDisponivel.getEmail().equalsIgnoreCase(emailEmprestar)).findFirst().orElse(null);

             //Metodo Funcional que verifica se o livro está disponivel para empréstimo
            reservasObjetoD.getLivrosDisponiveis().stream()

                    //Filtro que verifica o livro pelo titulo e compara o livro que o usuario deseja alugar
                    .filter(livrosDisponivel -> livrosDisponivel.getTituloDisponivel().getTitulo().equalsIgnoreCase(tituloEmprestado))

                    //O primeiro que encontrar será retornado
                    .findFirst()

                    //Estrutura condicional dentro do método funcional
                    .ifPresentOrElse(livroVerificar -> {

                        //Caso o livro esteja disponivel ele será adicionado na lista de empréstimo e removido dos disponíveis
                        System.out.println("Aluguel realizado com sucesso!!");

                        //Metodo que adiciona um livro a lista de alugados
                        reservasEmprestimoObjeto.setReservasEmprestado(new ReservasEmprestimo(estadoEmprestimo, livroVerificar.getTituloDisponivel().getTitulo(), usuarioVerificar));

                        //Metodo que remove o livro de dentro da lista dos livros disponíveis para aluguel
                        livroVerificar.getLivrosDisponiveis().remove(livroVerificar);

                        //Metodo que adiciona o livro emprestado ao historico de livros emprestados junto a data e hora do aluguel
                        historicoObjeto.setListaHistoricoReservas(new HistoricoEmprestimo(livroVerificar.getTituloDisponivel().getTitulo(), usuarioVerificar, dataHistorico));

                        //Metodo que salva um novo livro emprestado no arquivo dat do historico
                        HistoricoEmprestimoDat.salvarHistoricoEmprestimo(historicoObjeto.getListaHistoricoReservas());
                    },
                            //Caso o livro não esteja disponivel ele retornará essa exception
                            () -> {
                        throw new LivroIndisponivelExcepiton("Livro não está disponível para empréstimo!!!!");
                    }
                    );

            //Quebra de linha
            System.out.println();

            //Parâmetro break para retornar ao menu de Reserva quando o usuario for adicionado
            break;
        }

    }

    //Função que devolve um livro alugado para a biblioteca
    public static void devolverLivro(Scanner sc, ReservasEmprestimo reservasEmprestimoObjeto, ReservasDisponiveis reservasDisponiveisObjeto, Livro livroObjeto){

        //Quebra de linha
        System.out.println();

        //Titulo
        System.out.println("------------------------------LIVROS Á DEVOLVER------------------------------");

        //Parâmetro que limpa o ‘buffer’ da memória
        sc.nextLine();

        //Estrutura de repetição que exibe os livros emprestados
        for(ReservasEmprestimo exibirEmprestimo : reservasEmprestimoObjeto.getReservaEmprestado()){
            System.out.println(exibirEmprestimo);
        }

        //Linha de separação
        System.out.println("------------------------------------------------------------------------------------");

        //Mensagem perguntando qual livro será devolvido
        System.out.println("Digite o titulo do livro a ser devolvido: ");
        String tituloDevolver = sc.nextLine();

        //Metodo Funcional que verifica o livro que está sendo devolvido na lista de livros gerais da biblioteca
        Livro livroVerificarLista =  livroObjeto.getListaLivros().stream()
                .filter(livroDevolver -> livroDevolver.getTitulo().equalsIgnoreCase(tituloDevolver)).findFirst().orElse(null);

        //Metodo Funcional que verifica se o livro está disponivel para empréstimo
        reservasEmprestimoObjeto.getReservaEmprestado().stream()

                //Filtro que verifica o livro pelo título e compara o livro que o usuario deseja devolver
                .filter(livrosEmprestado -> livrosEmprestado.getTituloReserva().equalsIgnoreCase(tituloDevolver))

                //O primeiro que encontrar será retornado
                .findFirst()

                //Estrutura condicional dentro do método funcional
                .ifPresentOrElse(livroDevolver -> {

                            //Caso o livro esteja disponivel ele será adicionado na lista de empréstimo e removido dos disponíveis
                            System.out.println("Devolução realizada com sucesso!!");

                            //Variável que dirá com será o estado do livro após a devolução
                            String estadoDevolver = "DISPONÍVEL";



                            //Metodo que remove o livro Emprestado da lista de empréstimos
                            reservasDisponiveisObjeto.setLivrosDisponiveis(new ReservasDisponiveis(estadoDevolver, livroVerificarLista));

                            //Metodo que remove o livro da lista de emprestados
                            livroDevolver.getReservaEmprestado().remove(livroDevolver);


                        },
                        //Caso o livro não esteja disponivel para devolução ele retornará essa exception
                        () -> {
                            throw new LivroIndisponivelExcepiton("Livro não está na lista de devolução!!!!");
                        }
                );


        //Quebra de linha
        System.out.println();
    }

    //Função que exibe o historico de todos os livro emprestados
    public static void exibirHistorico(HistoricoEmprestimo historicoEmprestimoObjeto){

        //Quebra de linha
        System.out.println();

        //Titulo
        System.out.println("------------------------------HISTÓRICO DE EMPRÉSTIMOS------------------------------");


        //Estrutura de repetição que retorna o histórico de todos os livros emprestados
        for(HistoricoEmprestimo exibirHistorico : historicoEmprestimoObjeto.getListaHistoricoReservas()){
            System.out.println(exibirHistorico);

        }

        //Quebra de linha
        System.out.println();

    }

    //Função de exibir os livros disponíveis
    public static void exibirLivrosDisponiveis(ReservasDisponiveis reservasObjetoD){

        //Quebra de linha
        System.out.println();

        //Titulo
        System.out.println("------------------------------LIVROS DISPONÍVEIS------------------------------");

        //Estrutura de repetição que exibe todos os livros disponíveis
        for(ReservasDisponiveis exibirDisponiveis : reservasObjetoD.getLivrosDisponiveis()){
            System.out.println(exibirDisponiveis);
        }

        //Quebra de linha
        System.out.println();

    }

    //Função que exibe os livros emprestados
    public static void exibirLivrosEmprestimo(ReservasEmprestimo reservasEmprestimoObjeto){

        //Quebra de linha
        System.out.println();

        //Titulo
        System.out.println("------------------------------LIVROS EMPRESTADOS------------------------------");

        //Estrutura de repetição que exibe os livros emprestados
        for(ReservasEmprestimo exibirEmprestimo : reservasEmprestimoObjeto.getReservaEmprestado()){
            System.out.println(exibirEmprestimo);

        }

        //Quebra de linha
        System.out.println();

    }
}
