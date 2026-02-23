package TestCases;

import BaseFile.Base;
import org.testng.annotations.BeforeMethod;
import Call_Elements.Call_Elements;
import org.testng.annotations.Test;

import java.io.IOException;

public class Remove_Product_from_Cart extends Base {

    Call_Elements elements;

    @BeforeMethod
    public void init(){

        elements = new Call_Elements(driver);

    }

    @Test
    public void TestCase_003() throws IOException {

        elements.addLaptop();


    }


}
