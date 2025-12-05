package test.junit;

import java.time.LocalDateTime;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class PessoaTest {
  
  @Test
  void deveCalcularIdadeCorretamente(){
    Pessoa jessica = new Pessoa("Jessica", LocalDateTime.of(2000, 1, 1, 15, 0, 0));
    Assertions.assertEquals(25, jessica.getIdade());
  }

  @Test
  void deveRetornarSeEhMaiorDeIdade(){
    Pessoa jessica = new Pessoa("Jessica", LocalDateTime.of(2000, 1, 1, 15, 0, 0));
    Assertions.assertTrue(jessica.ehMaiorDeIdade());

    Pessoa joao = new Pessoa("João", LocalDateTime.of(2023, 1, 1, 15, 0, 0));
    Assertions.assertFalse(joao.ehMaiorDeIdade());
  }

  @Test
  void validarSeObjetoEstaNulo(){
    Pessoa pessoa = null;

    Assertions.assertNull(pessoa);
    
    pessoa = new Pessoa("Luciano", LocalDateTime.of(1995, 1, 1, 15, 0, 0));
    assertNotNull(pessoa);
    
  }
}
