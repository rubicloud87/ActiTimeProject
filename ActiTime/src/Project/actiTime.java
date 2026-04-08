package Project;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class actiTime 
{
	public static void main(String[] args) throws InterruptedException
	{
		
	WebDriver driver = new ChromeDriver();
	driver.get("http://localhost/login.do");
    driver.findElement(By.id("username")).sendKeys("admin");
    driver.findElement(By.name("pwd")).sendKeys("manager");
    driver.findElement(By.id("loginButton")).click();
    Thread.sleep(1000);
	driver.findElement(By.xpath("//div[text()='TASKS']")).click();
	
    Thread.sleep(1000);
	driver.findElement(By.xpath("//div[text()='Add New']")).click();
    driver.findElement(By.xpath("//div[text()='+ New Customer']")).click();
    Thread.sleep(1000);
	driver.findElement(By.id("customerLightBox_nameField")).sendKeys("hdfc_002");
	Thread.sleep(1000);
    driver.findElement(By.id("customerLightBox_descriptionField")).sendKeys("Banking Project");
	driver.findElement(By.xpath("//button[contains(text(),'active customer')]")).click();
	driver.findElement(By.xpath("//a[text()='Our Company']")).click();
	driver.findElement(By.xpath("//span[text()='Create Customer']")).click();
	}	
	
}
