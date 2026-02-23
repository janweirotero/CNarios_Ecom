package TestCases;

import BaseFile.Base;
import Call_Elements.Call_Elements;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Failed_payment_flow extends Base {

    Call_Elements elements;

    @BeforeMethod
    public void init(){

        elements = new Call_Elements(driver);

    }

    @Test
    public void Test_case006(){

        elements.addBluetoothSpeaker();
        elements.clickProceed();
        boolean check = elements.addressPaymentFailedFlow();
        Assert.assertTrue(check);

    }


}
