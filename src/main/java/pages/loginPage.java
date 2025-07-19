package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import utilities.driver_factory;
import utilities.utilityFetchProperty;

import java.io.IOException;

public class loginPage {
//    static WebDriver driver;
    public static void setUp() throws InterruptedException, IOException {
//        driver= new ChromeDriver();
        driver_factory.initializeddriver();//use this for driver factory program
        driver_factory.getDriver().get(utilityFetchProperty.fetchPropertyValue("url"));
        driver_factory.getDriver().manage().window().maximize();
        Thread.sleep(1000);


//        String baseurl = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
//        driver.get(baseurl);
//        Thread.sleep(2000);
//        driver.manage().window().maximize();
    }

    public static void login(String Username,String Password) throws InterruptedException {
        Thread.sleep(2000);
        WebElement username = driver_factory.getDriver().findElement(By.name("username"));
//        username.sendKeys("Admin");
        username.sendKeys(Username);
        WebElement password = driver_factory.getDriver().findElement(By.name("password"));
//        password.sendKeys("admin123");
        password.sendKeys(Password);
        WebElement loginbutton = driver_factory.getDriver().findElement(By.tagName("button"));
        loginbutton.click();
    }


    public static void homePageNavigation() {
        String expectedurl = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
        String actualurl = driver_factory.getDriver().getCurrentUrl();
        Assert.assertEquals(actualurl, expectedurl, "passed");
        driver_factory.getDriver().close();
    }

}
