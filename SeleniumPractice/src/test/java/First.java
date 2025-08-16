import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class First {
    @Test
    public void check() {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.google.com");
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.close();

//        Select s=new Select(driver.findElement(By.xpath("(//select[@name='q'])[1]")));
//        s.selectByIndex(0);
//        s.selectByValue("cvb");
//        s.selectByVisibleText("Java");
        //        s.selectByVisibleText("Java");
    }
}
