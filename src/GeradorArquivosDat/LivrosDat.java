package GeradorArquivosDat;

//Conexões com as demais classes
import ClasseLista.Livro;

//Bibliotecas
import javax.swing.*;
import java.io.*;
import java.io.File;
import java.util.List;

public class LivrosDat {

    //Atributos que definem o caminho em que o arquivo ficará alocado e o nome do próprio
    private static final String CAMINHO_ARQUIVO = "MyAppSettings";
    private static final String NOME_ARQUIVO ="Livro.dat";


    //Função que cria a pasta na qual o arquivo ser salvo
    private static File getFile(){

    //Variáveis que vai determinam que o arquivo seja salva direto na 'Pasta Biblioteca'
    String pastaArquivo = System.getProperty("Livros.Biblioteca");
    File dir = new File(pastaArquivo + File.separator + "Pasta Biblioteca");

    //Estrutura condicional que cria uma pasta caso não exista uma pasta correspondente dentro da máquina
    if(!dir.exists()){
        dir.mkdirs();
    }

    return new File(dir, "Livros.dat");
    }

    //Função que verifica se o livro cadastrado foi salvo de forma correta
    public static void salvarLivro(List<Livro> livrosSalvos){

        //Estrutura de tratamento que verificar os possíveis erros ao salvar o arquivo
        try(ObjectOutputStream oos = new ObjectOutputStream((new FileOutputStream(getFile())))){
            oos.writeObject(livrosSalvos);
            System.out.println("Arquivo dos livros atualizado com sucesso: " + getFile().getAbsolutePath());
        }
        catch (IOException excecaoVariavel){
            System.out.println("Erro ao salvar o arquivo: " + excecaoVariavel.getMessage());
        }
    }



}
