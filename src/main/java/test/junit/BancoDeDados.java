package test.junit;

import java.util.logging.Logger;

public class BancoDeDados {

  private static final Logger LOGGER = Logger.getLogger(BancoDeDados.class.getName());
  
  public static void iniciarConexao(){
    LOGGER.info("Iniciou conexão");
  }
    
  public static void finalizarConexao(){
    LOGGER.info("Finalizou conexão");
  }
  
  public static void inserirDados(Pessoa pessoa){
    //Insere pessoa no BD
    LOGGER.info("Inseriu dados");
  }
  
  public static void removerDados(Pessoa pessoa){
    //Remove pessoa no BD
    LOGGER.info("Removeu dados");
  }
}
