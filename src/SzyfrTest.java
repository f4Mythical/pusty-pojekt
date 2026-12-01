import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SzyfrTest {

    @Test
    void testszyfrujCezaremJezeliPustSlowo() {
        Assertions.assertEquals("",Szyfr.szyfrujcezarem("",23));
    }
    @Test
    void testSzyfrujCezaremJezeliKluczODdatniKrotszyOdAlfabetu(){
        Assertions.assertEquals("def",Szyfr.szyfrujcezarem("abc",3));
    }
    @Test
    void tesszyfrujCezaremLiteryWTekscieIKluczWychodziPozaAlfabet(){
        Assertions.assertEquals("abc",Szyfr.szyfrujcezarem("xyz",3));
    }
    @Test
    void testSzyfrujCezaremJezeliKluczUjemny(){
        Assertions.assertEquals("abc",Szyfr.szyfrujcezarem("def",-3));
    }
    @Test
    void testSzyfrujcezaremJezelikluczWiekszyOdDlugosciAlfabetu(){
        Assertions.assertEquals("def",Szyfr.szyfrujcezarem("abc",29));
    }
    @Test
    void testSzyfrujCezaremJezeliSpacjaWTekscie(){
        Assertions.assertEquals("cd ef",Szyfr.szyfrujcezarem("ab cd",2));
    }

}