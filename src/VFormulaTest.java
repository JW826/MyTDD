import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class VFormulaTest {
 @Test
    void Test00(){
     Assertions.assertEquals(0,VFormula.vformula(0,0));
 }

    @Test
    void Test05(){
        Assertions.assertEquals(0,VFormula.vformula(0,5));
    }
    @Test
    void Test100(){
        Assertions.assertEquals(0,VFormula.vformula(10,0));
    }
}