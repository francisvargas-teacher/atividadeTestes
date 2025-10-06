import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ContaBancariaTest {

    @Test
    void depositoPositivo(){
        ContaBancaria c2 = new ContaBancaria(100);
        c2.deposito(100);
        assertEquals(200,c2.getSaldo());
    }

    @Test
    void depositoNegativo(){
        ContaBancaria c3 = new ContaBancaria(100);

        assertThrows(IllegalArgumentException.class, () -> {
            c3.deposito(-50);
        });
    }
    @Test
    void saqueNegativo(){
        ContaBancaria c4 = new ContaBancaria(100);
        assertThrows(IllegalArgumentException.class, () -> {
            c4.saque(-50);
        });
    }
    @Test
    void valorMaiorSaldo(){
        ContaBancaria c5 = new ContaBancaria(100);
        assertThrows(IllegalArgumentException.class, () -> {
            c5.saque(200);
        });
    }
}
