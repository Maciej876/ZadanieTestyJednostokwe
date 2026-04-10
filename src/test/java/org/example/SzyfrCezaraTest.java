package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SzyfrCezaraTest {

    @Test
    void testszyfrCezaraJesliDEFA() {
        Assertions.assertEquals("def", SzyfrCezara.szyfrCezara("abc", 3));
    }
    @Test
    void testszyfrCezaraJesliXYZ() {
        Assertions.assertEquals("xyz", SzyfrCezara.szyfrCezara("abc", 3));
    }
    @Test
    void testszyfrCezaraJesliDEF() {
        Assertions.assertEquals("def", SzyfrCezara.szyfrCezara("abc", -3));
    }
    @Test
    void testszyfrCezaraJesliABCDA() {
        Assertions.assertEquals("abc", SzyfrCezara.szyfrCezara("def", 29));
    }
    @Test
    void testszyfrCezaraJesliABCDB() {
        Assertions.assertEquals("ab cd", SzyfrCezara.szyfrCezara("cd ef", 2));
    }

}