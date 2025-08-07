import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertions {
WebDriver driver ;


    @Test
    public void InvalidLoginSOft() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/v1/");
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secet_sauce");
        driver.findElement(By.id("login-button")).click();
        //driver.findElement(By.tagName("h3")).isDisplayed();
        String actualtext = driver.findElement(By.tagName("h3")).getText();
        SoftAssert softassert = new SoftAssert();
       softassert.assertEquals(actualtext , "Epic sadface: Username and password do not match any user in this service");
       softassert.assertTrue(driver.getCurrentUrl().contains("home.html") , "Url is not correct ");
       //softassert.assertAll();


    }
}