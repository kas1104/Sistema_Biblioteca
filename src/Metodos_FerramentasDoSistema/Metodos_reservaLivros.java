package Metodos_FerramentasDoSistema;

//Conexões com as classes entidades
import ClasseLista.Livro;
import ClasseLista.ReservasDisponiveis;
import ClasseLista.ReservasEmprestimo;
import ClasseLista.Usuario;
import ClasseLista.HistoricoEmprestimo;
import ExcecoesPersonalizadas.entity.LivroIndisponivelExcepiton;
import static Metodos_FerramentasDoSistema.MenuPrincipal.menuPrincipal;


//Bibliotecas
import java.time.LocalDate;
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
            System.out.println("QUAL OPERAÇÃO DESEJA REALIZAR: " +
                    "\n1-Realizar um emprestimo" +
                    "\n2-Exibir os livros Disponíveis para empréstimo" +
                    "\n3-Exibir os livros ja emprestados" +
                    "\n4-Exibir Histórico de Livros emprestados" +
                    "\n5-Ir para o menu principal" +
                    "\n6-Sair do sistema");
            int decidir = sc.nextInt();

            //Estrutura de Condição que exibe o método escolhido pelo usuario
            switch(decidir){

                //Metodo que puxa a função de realizar um empréstimo
                case 1:
                    cadastrarReservar(sc,livroObjeto, usuarioObjeto, reservaDisponivelObjeto, reservasEmprestimoObjeto, historicoObjeto);
                    break;

                //Metodo que puxa a função de exibir os livros disponíveis para empréstimo
                case 2:
                    exibirLivrosDisponives(reservaDisponivelObjeto);
                    break;

                //Metodo que puxa a função de exibir os livros já emprestados
                case 3:
                    exibirLivrosEmprestimo(reservasEmprestimoObjeto);
                    break;

                //Metodo que puxa a função de exibir o histórico de livros emprestados
                case 4:
                    exibirHistorico(historicoObjeto);
                    break;

                //Metodo que exibe o menu principal do sistema
                case 5:
                    menuPrincipal(sc, reservaDisponivelObjeto, reservasEmprestimoObjeto, livroObjeto, usuarioObjeto, historicoObjeto);
                    break;

                    //Parâmetro que encerra o sistema
                case 6:
                    System.exit(0);
                     break;

                    //Metodo que exibe uma mensagem caso haja algum valor digitado de forma incorreta
                default:
                    System.out.println("Digite um valor valido!!!");
                    break;
            }

        }while(true);
    }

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

        //Variavel que recebe a data e hora do sistema para salvar no historico
        LocalDate dataHistorico = LocalDate.now();

        //Quebra de linha
        System.out.println();

        //Parâmetro que limpa o ‘buffer’ da memória
        sc.nextLine();

        //Estrutura de repetição que adiciona um valor a lista de reservas
        for(int x = 0; x < reservasEmprestimoObjeto.getReservaEmprestado().size() + 1 ; x++){

            //Variavel utilizada para afirmar a cada adição que o livro está sendo Alugado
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
                        reservasEmprestimoObjeto.setReservasEmprestado(new ReservasEmprestimo(estadoEmprestimo, livroVerificar.getTituloDisponivel().getTitulo(), usuarioVerificar));
                        livroVerificar.getLivrosDisponiveis().remove(livroVerificar);
                        historicoObjeto.setListaHistoricoReservas(new HistoricoEmprestimo(livroVerificar.getTituloDisponivel().getTitulo(), usuarioVerificar, dataHistorico));
                    },
                            //Caso o livro não esteja disponivel ele retornará essa exception
                            () -> {
                        throw new LivroIndisponivelExcepiton("Livro não está disponível para empréstimo!!!!");
                    }
                    );

            //Parâmetro break para retornar ao menu de Reserva quando o usuario for adicionado
            break;
        }

    }

    //Função que devolve um livro alugado para a biblioteca
    public static void devolverLivro(){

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

            //Estrutura de condição que exibe a mensagem abaixa caso não haja nenhum valor
            if(exibirHistorico == null){
                System.out.println("Não há nenhum livro");
            }
        }

    }

    //Função de exibir os livros disponíveis
    public static void exibirLivrosDisponives(ReservasDisponiveis reservasObjetoD){

        //Quebra de linha
        System.out.println();

        //Titulo
        System.out.println("------------------------------LIVROS DISPONIVEIS------------------------------");

        //Estrutura de repetição que exibe todos os livros disponiveis
        for(ReservasDisponiveis exibirDisponiveis : reservasObjetoD.getLivrosDisponiveis()){
            System.out.println(exibirDisponiveis);

            //Estrutura Condicional que verifica se há algum valor dentro da List
            if(exibirDisponiveis == null){
                System.out.println("Nenhum livro Cadastrado");
            }
        }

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

            //Estrutura Condicional que verifica se há algum valor dentro da List
            if(exibirEmprestimo == null){
                System.out.println("Nenhum livro Cadastrado");
            }
        }
    }
}
