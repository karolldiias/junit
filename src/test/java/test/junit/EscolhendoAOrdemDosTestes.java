package test.junit;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class EscolhendoAOrdemDosTestes {

    @Order(4)
    @Test
    void validarFluxoA(){
      Assertions.assertTrue(true);
    }

    @Order(3)
    @Test
    void validarFluxoB(){
      Assertions.assertTrue(true);
    }

    @Order(2)
    @Test
    void validarFluxoC(){
      Assertions.assertTrue(true);
    }

    @Order(1)
    @Test
    void validarFluxoD(){
      Assertions.assertTrue(true);
    }
}
