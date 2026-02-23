package Call_Elements;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class Call_Elements {

    WebDriver driver;

    public Call_Elements(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//h6[normalize-space()=\"Wireless Headphones\"]/following-sibling::div[@class='mt-auto']")
    WebElement wirelessHeadphone;

    @FindBy(xpath = "//h6[normalize-space()=\"Smartphone Stand\"]/following-sibling::div[@class='mt-auto']")
    WebElement smartphoneStand;

    @FindBy(xpath = "//h6[normalize-space()=\"Laptop Backpack\"]/following-sibling::div[@class='mt-auto']")
    WebElement laptopBackpack;

    @FindBy(xpath = "//h6[normalize-space()=\"Bluetooth Speaker\"]/following-sibling::div[@class='mt-auto']")
    WebElement bluetoothSpeaker;

    @FindBy(xpath = "//button[normalize-space()='Proceed to Address']")
    WebElement clickProceedToAddress;

    @FindBy(xpath = "//button[normalize-space()='Proceed to Payment']")
    WebElement clickProceedToPayment;

    @FindBy(xpath = "//span[@class=\"MuiBadge-root css-chz7cr\"]")
    WebElement cartButton;

    @FindBy(xpath = "(//p[@class=\"MuiTypography-root MuiTypography-body1 css-1o5u7u9\"])[1]")
    WebElement getTheWirelessHeadphoneText;

    @FindBy(xpath = "(//p[@class=\"MuiTypography-root MuiTypography-body1 css-1o5u7u9\"])[2]")
    WebElement getTheQuantity;

    @FindBy(xpath = "//div[@class='space-y-4']//button[2]")
    WebElement addQty;

    @FindBy(xpath = "//div[@class='space-y-4']//button[1]")
    WebElement minusQty;

    @FindBy(xpath = "(//p[@class=\"MuiTypography-root MuiTypography-body1 css-1o5u7u9\"])[2]")
    WebElement textQty;

    @FindBy(xpath = "//div[@class=\"flex flex-col h-full justify-between\"]")
    List<WebElement> cartSpace;

    @FindBy(xpath = "(//input[@type=\"text\"])[1]")
    WebElement fname;

    @FindBy(xpath = "(//input[@type=\"text\"])[2]")
    WebElement lname;

    @FindBy(xpath = "/html[1]/body[1]/div[1]/div[2]/div[1]/div[1]/div[2]/div[1]/div[2]/div[1]/div[2]/div[1]/div[1]/div[1]/div[3]/div[1]/textarea[1]")
    WebElement address;

    @FindBy(xpath = "//button[normalize-space()='Pay Now']")
    WebElement payNowButton;

    @FindBy(xpath = "//h5[contains(text(),'\uD83C\uDF89 Order Placed Successfully!')]")
    WebElement successMessage;

    @FindBy(xpath = "//button[normalize-space()='Cancel']")
    WebElement cancelButton;

    @FindBy(xpath = "//button[normalize-space()='Back to Home']")
    WebElement goHomeButton;

    public void addHeadphone(){

        wirelessHeadphone.click();
        cartButton.click();

    }

    public void addSmartPhone(){

        smartphoneStand.click();
        cartButton.click();

    }

    public void checkTheCart(){

       String nameOfItem = getTheWirelessHeadphoneText.getText();
       String item = "Wireless Headphones ($120)";
       Assert.assertEquals(nameOfItem, item);


    }

    public void countQuantity(){

        String getQty = getTheQuantity.getText();
        int Qty = Integer.parseInt(getQty);
        Assert.assertEquals(Qty,1);

    }

    public void addQuantity(){

        String defaultQty = textQty.getText();
        int defaultQuality = Integer.parseInt(defaultQty);
        addQty.click();
        int newQtyAfterClick = Integer.parseInt(defaultQty);
        Assert.assertEquals(defaultQuality, newQtyAfterClick);

    }

    public void substractQuantity(){

        minusQty.click();
        String defaultQty = textQty.getText();
        int newQtyAfterClick = Integer.parseInt(defaultQty);
        Assert.assertEquals(newQtyAfterClick, 1);
    }

    public void addLaptop() throws IOException {

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,400)");
        laptopBackpack.click();
        cartButton.click();
        minusQty.click();

        int getCount = cartSpace.size();
        if (getCount == 1){
            System.out.println("The Item has been removed");
        }

        File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(src, new File("C:\\Users\\User\\Documents\\selenium\\Cnarios.png"));


    }

    public void addBluetoothSpeaker(){

        bluetoothSpeaker.click();
        cartButton.click();

    }

    public void clickProceed(){

        clickProceedToAddress.click();

    }

    public void verifyPaymentButton(){

        Assert.assertFalse(clickProceedToPayment.isEnabled());

    }


    public boolean addressPaymentSuccessFlow(String message){

        fname.sendKeys("Jan Weir");
        lname.sendKeys("Otero");
        address.sendKeys("Bay Laguna");

        clickProceedToPayment.click();
        payNowButton.click();

        String getMessage = successMessage.getText();
        return  getMessage.equalsIgnoreCase(message);

    }

    public boolean addressPaymentFailedFlow(){

        fname.sendKeys("Jan Weir");
        lname.sendKeys("Otero");
        address.sendKeys("Bay Laguna");

        clickProceedToPayment.click();
        cancelButton.click();

        return goHomeButton.isEnabled();

    }



}
