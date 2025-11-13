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
    @Test
    void Test11(){
        Assertions.assertEquals(19.739,VFormula.vformula(1,1));
    }
    @Test
    void Test23(){
        Assertions.assertEquals(355.306,VFormula.vformula(2,3),0.001);
    }
    @Test
    void Test13(){
        Assertions.assertEquals(177.652,VFormula.vformula(1,3),0.001);
    }
    @Test
    void Test33(){
        Assertions.assertEquals(532.958,VFormula.vformula(3,3),0.001);
    }
    @Test
    void Test54(){
        Assertions.assertEquals(1579.136,VFormula.vformula(5,4),0.001);
    }
    @Test
    void Test12(){
        Assertions.assertEquals(78.95,VFormula.vformula(1,2),0.01);
    }
    @Test
    void Test52(){
        Assertions.assertEquals(394.784,VFormula.vformula(5,2),0.001);
    }


}