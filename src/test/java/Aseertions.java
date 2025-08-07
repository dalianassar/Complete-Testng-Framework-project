import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Aseertions {
    WebDriver driver ;
    @BeforeMethod
    public void setup() {

        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/v1/");
    }

    @Test
    public void InvalidLogin() {

        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secet_sauce");
        driver.findElement(By.id("login-button")).click();
       driver.findElement(By.tagName("h3")).isDisplayed();
        String actualtext = driver.findElement(By.tagName("h3")).getText();
        Assert.assertEquals(actualtext , "Epic sadface: Username and password do not match any user in this service");
        Assert.assertTrue(driver.getCurrentUrl().contains("idext.html") , "Url is not correct ");



    }
    @Test
    public void InvalidLoginSoft() {

        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secet_sauce");
        driver.findElement(By.id("login-button")).click();
        driver.findElement(By.tagName("h3")).isDisplayed();
        String actualtext = driver.findElement(By.tagName("h3")).getText();
        Assert.assertEquals(actualtext , "Epic sadface: Username and password do not match any user in this service");
        Assert.assertTrue(driver.getCurrentUrl().contains("idext.html") , "Url is not correct ");



    }


    @AfterTest
    public void tardown() {
        driver.quit();

    }
}