package GeradorArquivosDat;

//Conexões com as demais classes
import ClasseLista.HistoricoEmprestimo;

//Bibliotecas
import java.io.*;
import java.util.List;

public class HistoricoEmprestimoDat implements Serializable {

    //Atributos que definem o o caminho em que o arquivo ficará alocado e o nome do próprio
    private static final String CAMINHO_ARQUIVO = "MyAppSettings";
    private static final String NOME_ARQUIVO ="HistoricoEmprestimo.dat";

    //função que define a criação do nome do arquivo e da pasta
    private static File getFile(){

        //Variáveis que vai determinam que o arquivo seja salva direto na 'Pasta Biblioteca'
        String pastaArquivo = System.getProperty("HistoricoEmprestimo.Biblioteca");
        File dir = new File(pastaArquivo + File.separator + "Pasta Biblioteca");

        //Estrutura condicional que cria a pasta caso não exista dentro da máquina
        if(!dir.exists()){
            dir.mkdirs();
        }

        return new File(dir, "HistoricoEmprestimo.dat");
    }

    //Função que verifica se o histórico foi salvo de forma correta
    public static void salvarHistoricoEmprestimo(List<HistoricoEmprestimo> usuariosSalvos){

        //Estrutura de tratamento que verificar os possíveis erros ao salvar o arquivo
        try(ObjectOutputStream oos = new ObjectOutputStream((new FileOutputStream(getFile())))){
            oos.writeObject(usuariosSalvos);
            System.out.println("Arquivo do Historico de Emprestimos atualizado com sucesso: " + getFile().getAbsolutePath());
        }
        catch (IOException excecaoVariavel){
            System.out.println("Erro ao salvar o arquivo: " + excecaoVariavel.getMessage());
        }
    }

}
