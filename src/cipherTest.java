import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class cipherTest {

//    @Test
//    void testCipherCeasar_WhereEmptyString() {
//        Assertions.assertEquals("",cipher.cipherCeasar("",69));
//    }
//    @Test
//    void testCipherCeasar_WhereKeyPositiveShorterThanAlphabet() {
//        Assertions.assertEquals("def",cipher.cipherCeasar("abc",3));
//    }
//    @Test
//    void testCipherCeasar_WhereLooping() {
//        Assertions.assertEquals("abc",cipher.cipherCeasar("xyz",3));
//    }
//    @Test
//    void testDecipherCeasar_WhereNegativeKey() {
//        Assertions.assertEquals("xyz",cipher.cipherCeasar("abc",-3));
//    }
//    @Test
//    void testDecipherCeasar_WhereKeyBiggerThanAlphabetLength() {
//        Assertions.assertEquals("def",cipher.cipherCeasar("abc",29));
//    }
//    @Test
//    void testDecipherCeasar_WhereWhitespaceInString() {
//        Assertions.assertEquals("cd ef",cipher.cipherCeasar("ab cd",2));
//    }

//    @Test
//    void testCipherCeasar2_WhereEmptyString() {
//        Assertions.assertEquals("",cipher.cipherCeasar2("",69));
//    }
//    @Test
//    void testCipherCeasar2_WhereKeyPositiveShorterThanAlphabet() {
//        Assertions.assertEquals("def",cipher.cipherCeasar2("abc",3));
//    }
//    @Test
//    void testCipherCeasar2_WhereLooping() {
//        Assertions.assertEquals("abc",cipher.cipherCeasar2("xyz",3));
//    }
//    @Test
//    void testDecipherCeasar2_WhereNegativeKey() {
//        Assertions.assertEquals("xyz",cipher.cipherCeasar2("abc",-3));
//    }
//    @Test
//    void testDecipherCeasar2_WhereKeyBiggerThanAlphabetLength() {
//        Assertions.assertEquals("def",cipher.cipherCeasar2("abc",29));
//    }
//    @Test
//    void testDecipherCeasar2_WhereWhitespaceInString() {
//        Assertions.assertEquals("cd ef",cipher.cipherCeasar2("ab cd",2));
//    }

    @Test
    void testCipherSquare_WhereBlank(){
        Assertions.assertEquals("",cipher.cipherSquare(""));
    }
    @Test
    void testCipherSquare_WhereLengthPowerOf2(){
        Assertions.assertEquals("peis",cipher.cipherSquare("pies"));
    }
    @Test
    void testCipherSquare_WhereOneLineEmpty(){
        Assertions.assertEquals("pgmrr_aa_",cipher.cipherSquare("program"));
    }
    @Test
    void testCipherSquare_WhereTwoLinesEmpty(){
        Assertions.assertEquals("prs_rat_oma_gi__",cipher.cipherSquare("programista"));
    }
}