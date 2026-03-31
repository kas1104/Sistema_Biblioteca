package GeradorArquivosDat;

import ClasseLista.Usuario;

import java.io.*;
import java.util.List;

public class UsuarioDat {

    //Atributos que definem o caminho em que o arquivo ficará alocado e o nome do próprio
    private static final String CAMINHO_ARQUIVO = "MyAppSettings";
    private static final String NOME_ARQUIVO ="Usuarios.dat";

    //Função que cria a pasta na qual o arquivo ser salvo
    private static File getFile(){

        //Variáveis que vai determinam que o arquivo seja salva direto na 'Pasta Biblioteca'
        String pastaArquivo = System.getProperty("Usuarios.Biblioteca");
        File dir = new File(pastaArquivo + File.separator + "Pasta Biblioteca");

        //Estrutura condicional que cria a pasta caso não exista dentro da máquina
        if(!dir.exists()){
            dir.mkdirs();
        }

        return new File(dir, "Usuarios.dat");
    }

    //Função que verifica se o usuário cadastrado foi salvo de forma correta
    public static void salvarUsuarios(List<Usuario> usuariosSalvos){

        //Estrutura de tratamento que verificar os possíveis erros ao salvar o arquivo
        try(ObjectOutputStream oos = new ObjectOutputStream((new FileOutputStream(getFile())))){
            oos.writeObject(usuariosSalvos);
            System.out.println("Arquivo dos Usuários atualizado com sucesso: " + getFile().getAbsolutePath());
        }
        catch (IOException excecaoVariavel){
            System.out.println("Erro ao salvar o arquivo: " + excecaoVariavel.getMessage());
        }
    }

}
