package TestCases;

import BaseFile.Base;
import Call_Elements.Call_Elements;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Successful_payment_flow extends Base {

    Call_Elements elements;

    @BeforeMethod
    public void init(){

        elements = new Call_Elements(driver);

    }

    @Test
    public void TestCase_005(){

        String successMessageDisplay = "//h5[contains(text(),'\uD83C\uDF89 Order Placed Successfully!')]";

        elements.addBluetoothSpeaker();
        elements.clickProceed();
        boolean check = elements.addressPaymentSuccessFlow(successMessageDisplay);
        Assert.assertTrue(check);

    }

}
