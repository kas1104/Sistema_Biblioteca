package Metodos_FerramentasDoSistema;

//Conexões com as demais classes entidades
import ClasseLista.*;
import ExcecoesPersonalizadas.entity.DataInvalidaException;
import GeradorArquivosDat.LivrosDat;

import static Metodos_FerramentasDoSistema.Cadastrar_Usuario.menuUsuario;
import static Metodos_FerramentasDoSistema.MenuPrincipal.menuPrincipal;
import static Metodos_FerramentasDoSistema.Metodos_reservaLivros.menuEmprestimos;

//Bibliotecas
import java.io.Serializable;
import java.time.LocalDate;
import java.util.Collections;
import java.util.Scanner;



public class MetodosDoSistema implements Serializable {

    //Função que possui o menu do sistema
    public static void menuBiblioteca(Scanner sc, Livro livroObjeto, Usuario usuarioObjeto,
                                      ReservasDisponiveis reservasDisponiveisObjeto,
                                      ReservasEmprestimo reservasEmprestimoObjeto, HistoricoEmprestimo historicoObjeto) throws Exception {

     //Estrutura de repetirão que retorna ao menu sempre que houver algum erro
      do {

              //Titulo
              System.out.println("######################SISTEMA DE BIBLIOTECA######################");

              //Mensagem que pergunta ao usuario qual operação ele deseja realizar
              System.out.println("""
                      QUAL OPERAÇÃO DESEJA REALIZAR:\
                      
                      1-Cadastrar novo livro\
                      
                      2-Listar os Livros\
                      
                      3-Buscar Livro\
                      
                      4-Exibir Lista Organizada\
                      
                      5-Ir ao menu Principal\
                      
                      6-Sair do Sistema""");
              int decidir = sc.nextInt();

              //Estrutura de condição que puxa uma das funções pelo valor digitado pelo usuário
              switch(decidir){
                  case 1:
                      //Metodo que puxa a função de cadastrar um livro
                      cadastrarLivro(sc, livroObjeto, reservasDisponiveisObjeto);
                      break;

                      //Metodo que puxa a função de exibir os livros
                  case 2:
                      listarLivro(livroObjeto);
                      break;

                      //Metodo que puxa a função de buscar um livro especifico
                  case 3:
                      buscarLivro(sc, livroObjeto);
                      break;

                      //Metodo que puxa a função de exibir os livros em ordem alfabética
                  case 4:
                      exibirLivrosTitulo(livroObjeto);
                      break;

                      //Metodo que puxa o menu Principal
                  case 5:
                      menuPrincipal(sc, reservasDisponiveisObjeto, reservasEmprestimoObjeto, livroObjeto, usuarioObjeto, historicoObjeto);
                      break;

                      //Parâmetro que encerra o sistema
                  case 6:
                      System.exit(0);
                      break;

                      //Metodo ‘default’ caso o usuário não digite um valor correspondente aos do menu
                  default:
                      System.out.println("Digite um valor valido!!");
                      break;
              }

          //O while é true porque ele retornará ao menu sempre que houver algum erro
      }while(true);
}


    //Função que cadastrar um livro na Lista
    public static void cadastrarLivro(Scanner sc, Livro livroObjeto, ReservasDisponiveis reservasDisponiveisObjeto) throws Exception{
        //Quebra de linha
        System.out.println();

        //Titulo
        System.out.println("******************CADASTRO DE LIVROS******************");

        //Parâmetro que limpa o ‘buffer’ da memória
        sc.nextLine();

        for(int x = 0; x < livroObjeto.getListaLivros().size() + 1; x++) {
            String estadoLivro = "LIVRE";

            //Mensagem que pergunta qual o nome do livro
            System.out.println("Digite o titulo do livro: ");
            String titulo = sc.nextLine();

            //Mensagem que pergunta o nome do autor do livro
            System.out.println("Digite o nome do Autor: ");
            String autor = sc.nextLine();

            //Mensagens que perguntam o ano, mes e dia de publicação do livro
            System.out.println("Digite o Ano de Publicação do livro: ");
            int ano = sc.nextInt();

            System.out.println("Digite o Mês de Publicação do livro: ");
            int mes = sc.nextInt();

            System.out.println("Digite o Dia de Publicação do livro: ");
            int dia = sc.nextInt();

            //Variável do tipo LocalDate que organiza os valores numa data já formatada
            LocalDate dataPublicacao = LocalDate.of(ano, mes, dia);
            LocalDate dataHoje = LocalDate.now();


            //Estrutura de condição que verifica se a data colocada não passa da data Atual
            if(dataPublicacao.isBefore(dataHoje)) {

                //Caso ela esteja correta ela adiciona o valor a lista
                livroObjeto.setListaLivros(new Livro(titulo, autor, dataPublicacao));

                //Metodo que adiciona o livro cadastrado a lista dos livros disponíveis
                reservasDisponiveisObjeto.setLivrosDisponiveis(new ReservasDisponiveis(estadoLivro, livroObjeto.getListaLivros().getLast()));

                //Metodo que salva a lista de livros num arquivo .dat
                LivrosDat.salvarLivro(livroObjeto.getListaLivros());

                //Mensagem que mostra que o cadastro foi efetuado com sucesso e mostra o livro adicionado
                System.out.println("Livro Cadastrado com sucesso: \n" + livroObjeto.getListaLivros().getLast());
            }
            else{
                //Caso não ela retorna uma exception e volta para o menu
                throw new DataInvalidaException("Data Invalida!! livro ainda não lançado");
            }

            //Quebra de linha
            System.out.println();

            //Parâmetro break que para e retorna ao menu
            break;
        }

    }

    //Função que lista os livros cadastrados
    public static void listarLivro(Livro livroObjeto){

        //Quebra de linha
        System.out.println();

        //Titulo
        System.out.println("----------------------LIVROS DA BIBLIOTECA----------------------");

        //Estrutura de repetição que irá exibir os itens dentro da lista
            for(Livro exibir : livroObjeto.getListaLivros()){
                System.out.println(exibir);
            }

        //Quebra de linha
        System.out.println();
    }

    //Função que exibe os livros ordenados pelo título
    public static void exibirLivrosTitulo(Livro livroObjeto){

        //Quebra de Linha
        System.out.println();

        //Titulo
        System.out.println("----------------------LIVROS ORGANIZADOS POR ORDEM ALFABÉTICA----------------------");

        //Metodo Lambda que realiza a organização da lista de forma alfabética
            Collections.sort(livroObjeto.getListaLivros(), Livro::compareTo);

        //Estrutura de repetição que exibe os valores dentro da lista organizada
        for(Livro exibirOrganizado : livroObjeto.getListaLivros()){
            System.out.println(exibirOrganizado);
        }


        //Quebra de linha
        System.out.println();

    }

    //Função que pergunta ao usuario qual livro ele deseja buscar especificamente
    public static void buscarLivro(Scanner sc, Livro livroObjeto){

        //Quebra de linha
        System.out.println();

        //Parâmetro que limpa o ‘buffer’ da memória
        sc.nextLine();

        //Titulo
        System.out.println("----------------------BUSCAR LIVRO DA BIBLIOTECA----------------------");

        //Mensagem que pergunta ao usuario qual livro ele deseja buscar
        System.out.println("Deseja buscar qual livro: ");
        String nomeLivro = sc.nextLine();

        //Metodo Funcional que realiza a busca por titulo do livro que o usuário deseja achar
        livroObjeto.getListaLivros().stream()
                //Parâmetro filter que realizar o filtro da busca do usuario
                .filter(procurarTitulo -> procurarTitulo.getTitulo().equalsIgnoreCase(nomeLivro))
                //Parâmetro que retorna o primeiro elemento encontrado na lista
                .findFirst()
                //Parâmetro condicional que exibe o livro caso o encontre, caso não ele devolve um NullPointerException junto ao uma mensagem
                .ifPresentOrElse(livroLista -> {
                    System.out.println("Livro: " + livroLista);
                },
                () -> {
                    throw new NullPointerException("livro não Encontrado!!");
                }
                );

        //Quebra de linha
        System.out.println();
    }
}
