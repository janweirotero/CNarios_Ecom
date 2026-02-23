package TestCases;

import BaseFile.Base;
import org.testng.annotations.BeforeMethod;
import Call_Elements.Call_Elements;
import org.testng.annotations.Test;

public class Billing_form_validation extends Base {

    Call_Elements elements;

    @BeforeMethod
    public void init(){

        elements = new Call_Elements(driver);

    }

    @Test
    public void TestCase_004(){

        elements.addBluetoothSpeaker();
        elements.clickProceed();
        elements.verifyPaymentButton();



    }
}
