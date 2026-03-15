
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage {

    WebDriver driver;

    public CheckoutPage(WebDriver driver)
    {
        this.driver = driver;
    }

    public void enterDetails() throws Exception
    {
        driver.findElement(By.id("first-name")).sendKeys("Anand");
        Thread.sleep(1000);
        
        driver.findElement(By.id("last-name")).sendKeys("Siddharth");
        Thread.sleep(1000);
        driver.findElement(By.id("postal-code")).sendKeys("201301");
        Thread.sleep(1000);
        driver.findElement(By.id("continue")).click();
        Thread.sleep(1000);
    }

    public void finishOrder() throws Exception
    {
        driver.findElement(By.id("finish")).click();
        Thread.sleep(1000);
    }
}