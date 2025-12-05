package test.junit;

import java.time.LocalDateTime;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ConsultarDadosDePessoaTest {
  
  @BeforeAll
  static void configuraConexao(){
    BancoDeDados.iniciarConexao();
  }

  @BeforeEach
  void inserirDadosParaTeste(){
    BancoDeDados.inserirDados(new Pessoa("João", LocalDateTime.of(2000, 1, 1, 15, 0, 0)));
  }

  @AfterEach
  void removeDadosDoTeste(){
    BancoDeDados.removerDados(new Pessoa("João", LocalDateTime.of(2000, 1, 1, 15, 0, 0)));
  } 
  
  @Test
  void validarTesteDeRetorno(){
    Assertions.assertTrue(true);
    
  }

  @AfterAll
  static void finalizarConexao(){
    BancoDeDados.finalizarConexao();
  }
}
