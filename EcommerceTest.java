import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;

public class EcommerceTest {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.myntra.com");
        System.out.println("Title: " + driver.getTitle());
        driver.findElement(By.className("desktop-searchBar")).sendKeys("Shirt\n");
        Thread.sleep(2000);
        System.out.println("After Search Title: " + driver.getTitle());
        driver.findElement(By.xpath("(//li[@class='product-base'])[1]")).click();
        Thread.sleep(2000);
        for (String tab : driver.getWindowHandles()) {
            driver.switchTo().window(tab);
        }
        try {
            driver.findElement(By.xpath("//button[contains(text(),'M')]")).click();
            Thread.sleep(1000);
            driver.findElement(By.xpath("//div[text()='ADD TO BAG']")).click();
            System.out.println("Product Added To Bag - PASS");
        } catch (Exception e) {
            System.out.println("Add to Bag button not found");
        }
        Thread.sleep(2000);
        driver.quit();
        System.out.println("Ecommerce Project Test Completed!");
    }
}
