package TestCases;

import BaseFile.Base;
import Call_Elements.Call_Elements;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Add_Product_And_Verify extends Base {

    Call_Elements elements;

    @BeforeMethod
    public void initPages() {
        elements = new Call_Elements(driver);
    }

    @Test
    public void TestCase_01(){

     elements.addHeadphone();
     elements.checkTheCart();
     elements.countQuantity();


    }

}
