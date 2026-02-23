package TestCases;

import BaseFile.Base;
import Call_Elements.Call_Elements;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Increase_and_Decrease_qty extends Base {

    Call_Elements elements;

    @BeforeMethod
    public void init(){
        elements = new Call_Elements(driver);
    }

    @Test
    public void TestCase_002(){

        elements.addSmartPhone();
        elements.addQuantity();
        elements.substractQuantity();

    }



}
