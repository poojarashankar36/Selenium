import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.TimeUnit;

public class WindowHandling {
    @Test
    public void handleMultipleWindows() throws InterruptedException {
        WebDriver driver;
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.get("https://www.geeksforgeeks.org/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));
        String parentWindow = driver.getWindowHandle();
        String parentWinTitle=driver.getTitle();
        System.out.println(parentWinTitle);
        //Thread.sleep(2000);


        JavascriptExecutor js = ((JavascriptExecutor) driver);
        js.executeScript("window.scrollBy(0,500)");


        // to select a particular course1
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5000));
        WebElement course1=driver.findElement(By.xpath("(//div[@title='DSA to Development: A Complete Guide'])"));//change as per courses
        wait.until(ExpectedConditions.visibilityOf(course1));
        course1.click();

        driver.switchTo().window(parentWindow);
        Assert.assertEquals(driver.getTitle(),parentWinTitle);
        Thread.sleep(5000);

        // to select a particular course2
        wait=new WebDriverWait(driver,Duration.ofSeconds(5000));
        WebElement course2=driver.findElement(By.xpath("(//div[@title='JAVA Backend Development - Live'])"));//change as per courses
        wait.until(ExpectedConditions.visibilityOf(course2));
        course2.click();

        driver.switchTo().window(parentWindow);
        Assert.assertEquals(driver.getTitle(),parentWinTitle);
        Thread.sleep(5000);

        // to select a particular course3
        wait=new WebDriverWait(driver,Duration.ofSeconds(5000));
        WebElement course3=driver.findElement(By.xpath("(//div[@title='Tech Interview 101 - From DSA to System Design for Working Professionals'])"));//change as per courses
        wait.until(ExpectedConditions.visibilityOf(course2));
        course3.click();

        driver.switchTo().window(parentWindow);
        Assert.assertEquals(driver.getTitle(),parentWinTitle);
        Thread.sleep(5000);

        //go to all child windows one by one and close and move back to parent window and close ,
        Set<String> allWindows=driver.getWindowHandles();
        Iterator <String> i= allWindows.iterator();
        while(i.hasNext()){
            String childWin=i.next();
            if(!parentWindow.equals(childWin)){
                driver.switchTo().window(childWin);
                System.out.println(driver.getTitle());
                Thread.sleep(2000);
                driver.close();
            }
        }
        driver.switchTo().window(parentWindow);
        driver.quit();
        //        s.selectByVisibleText("Java");
    }
}
