package BaseFile;

import Call_Elements.Call_Elements;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.BeforeMethod;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;


public class Base {

    public WebDriver driver;


    @BeforeMethod(alwaysRun = true)
    public void Driver_Initialization() throws IOException {

        // This is where the drivers are being initialize
        Properties prop = new  Properties();
        FileInputStream location = new FileInputStream("C:\\Users\\User\\IdeaProjects\\CNarios_Ecom\\src\\test\\java\\BaseFile\\BrowserName");
        prop.load(location);

        String getBrowserName = prop.getProperty("Browser");

        if (getBrowserName.equalsIgnoreCase("Chrome")) {

            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
        }
        else if(getBrowserName.equalsIgnoreCase("Firefox")){

            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver();
        }

        driver.manage().window().maximize();
        driver.get("https://www.cnarios.com/challenges/product-purchasing");



    }

    //@AfterMethod()
    public void End(){

        driver.quit();

    }


}
