package test.junit;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ExcepctiosTest {
  
  @Test
  void validarCenarioDeExceçãoNaTransferencia(){
    Conta contaOrigem = new Conta ("123456", 0);
    Conta contaDestino = new Conta ("654321", 100);

    TransferenciaEntreContas transferenciaEntreContas = new TransferenciaEntreContas();

    Assertions.assertThrows(IllegalArgumentException.class, () ->
      transferenciaEntreContas.transfere(contaOrigem, contaDestino, -1));
  }
}
