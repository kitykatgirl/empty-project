import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class cipherTest {

    @Test
    void testCipherCeasar_WhereEmptyString() {
        Assertions.assertEquals("",cipher.cipherCeasar("",69));
    }
    @Test
    void testCipherCeasar_WhereKeyPositiveShorterThanAlphabet() {
        Assertions.assertEquals("def",cipher.cipherCeasar("abc",3));
    }
    @Test
    void testCipherCeasar_WhereLooping() {
        Assertions.assertEquals("abc",cipher.cipherCeasar("xyz",3));
    }
    @Test
    void testDecipherCeasar_WhereNegativeKey() {
        Assertions.assertEquals("def",cipher.cipherCeasar("abc",-3));
    }
    @Test
    void testDecipherCeasar_WhereKeyBiggerThanAlphabetLength() {
        Assertions.assertEquals("abc",cipher.cipherCeasar("def",29));
    }
    @Test
    void testDecipherCeasar_WhereWhitespaceInString() {
        Assertions.assertEquals("cd ef",cipher.cipherCeasar("ab cd",2));
    }
}