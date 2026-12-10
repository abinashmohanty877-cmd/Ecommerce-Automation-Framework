package bootstrapdropdown;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Dropdown {

	public static void main(String[] args) 
	{
      WebDriver driver = new ChromeDriver();
      driver.manage().window().maximize();
      driver.get("https://www.hdfc.bank.in/");
		driver.findElement(By.id("combobox-producttype-0")).click();

		List<WebElement> allProducts = driver.findElements(By.xpath("//a[@class='option-text']"));
		for(WebElement ele : allProducts)
		{
			if(ele.getText().equals("Home Insurance"))
			{
				ele.click();
				break;
			}
		}
	}
}