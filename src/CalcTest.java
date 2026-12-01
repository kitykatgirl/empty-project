import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class CalcTest {

    @Test
    void testSum_ResultWholeNumbers() {
        Assertions.assertEquals(5,Calc.sum(2,3));
    }
    @Test
    void testDivision_ResultWholeNumbers(){
        Assertions.assertEquals(3,Calc.division(12,4));
    }
    @Test
    void testDivision_ResultDecimals(){
        Assertions.assertEquals(2.5,Calc.division(10,4));
    }
    @Test
    void testIsPrime_WhenNotPrime(){
        Assertions.assertFalse(Calc.isPrime(12));
    }
    @Test
    void testIsPrime_WhenOddPrime(){
        Assertions.assertTrue(Calc.isPrime(17));
    }
    @Test
    void testIsPrime_WhenCompoundPrime(){
        Assertions.assertFalse(Calc.isPrime(10));
    }
    @Test
    void testIsPrime_WhenPrimePower(){
        Assertions.assertFalse(Calc.isPrime(25));
    }
}