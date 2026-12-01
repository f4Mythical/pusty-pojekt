import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KalkulatorTest {

    @Test
    void testSumaJezeliLiczbyCalkowite() {
        Assertions.assertEquals(5,Kalkulator.suma(2,3));
    }

    @Test
    void testPodzielJezeliWynikCalkowity(){
        Assertions.assertEquals(3,Kalkulator.podziel(12,4));
    }
}