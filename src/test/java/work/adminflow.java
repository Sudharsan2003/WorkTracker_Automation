package work;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class adminflow {
	
	WebDriver driver;
	WebDriverWait wait;
	
	@BeforeTest
	public void setup() {
		driver = new EdgeDriver();
		driver.manage().window().maximize();
		wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		driver.get("https://employee-worktrack-5lmu.vercel.app/login");
	}
	@Test(priority = 1)
	public void adlogin() {
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='email']"))).sendKeys("trump@gmail.com");
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("trump");
	    driver.findElement(By.xpath("//button[contains(text(),'Login')]")).click();
	    wait.until(ExpectedConditions.urlContains("/admin"));
	    String actual = driver.getCurrentUrl();
        String expected = "https://employee-worktrack-5lmu.vercel.app/admin";
        Assert.assertEquals(actual, expected);
	}
	@Test(priority = 2, dependsOnMethods = "adlogin")
	public void adoverview() {
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'overview')]"))).click();
		String actual = driver.getCurrentUrl();
        String expected = "https://employee-worktrack-5lmu.vercel.app/admin";
        Assert.assertEquals(actual, expected);
	}
	@Test(priority = 3, dependsOnMethods = "adoverview")
	public void ademployee() {
	    wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'employees')]"))).click();
	    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//input[contains(@class,'w-full px-3')])[1]"))).sendKeys("modi");
	    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@type='email']"))).sendKeys("modi@gmail.com");
	    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@type='password']"))).sendKeys("EmpTest@456#Test");
	    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//input[contains(@class,'w-full px-3')])[4]"))).sendKeys("Engineering");
	    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//input[contains(@class,'w-full px-3')])[5]"))).sendKeys("Tester");
	    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@type='number']"))).sendKeys("150000");
	    WebElement role = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//select[contains(@class,'w-full px-3')]")));
	    Select sel = new Select(role);
	    sel.selectByValue("employee");
	    wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'Add')]"))).click();
	    wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'Export')]"))).click();
	    WebElement popup = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(
	                By.xpath("//span[contains(text(),'Employee')]")
	            )
	        );
	        String actual = popup.getText();
	        String expected = "Employee created successfully";
	        Assert.assertEquals(actual, expected);
	}
	@Test(priority = 4, dependsOnMethods = "ademployee")
	public void adattend() throws InterruptedException {
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'attendance')]"))).click();
		WebElement drop = wait.until(
				ExpectedConditions.visibilityOfElementLocated(
						By.xpath("//select[contains(@class,'border rounded-lg')]")
						)
				);
		Select sell = new Select(drop);
		sell.selectByValue("all");
		driver.findElement(By.xpath("(//button[contains(text(),'Download Excel')])[2]")).click();
	    wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'See')]"))).click();
	    WebElement hideBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'Hide')]")));
	    hideBtn.click();
	    wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//div[contains(@class,'fixed inset-0')]")));
	    wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'Export')]"))).click();
	    wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'CSV')]"))).click();
	    Thread.sleep(5000);
    	File file = new File("C:\\Users\\91934\\Downloads\\employees.csv");
    	Assert.assertEquals(file.exists(), true,
    	"Excel file was not downloaded!");
	    
	}
	@Test(priority = 5, dependsOnMethods = "adattend")
	public void adleave() {
	    wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//div[contains(@class,'fixed inset-0')]")));
	    WebElement leave = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'leaves')]")));
	    leave.click();
	    wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(@class,'text-green-600')]"))).click();
	    WebElement popup = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(
	                By.xpath("//span[contains(text(),'Leave approved successfully')]")
	            )
	        );
	        String actual = popup.getText();
	        String expected = "Leave approved successfully";
	        Assert.assertEquals(actual, expected);
	}
	@Test(priority = 6, dependsOnMethods = "adleave")
	public void adsalary() throws InterruptedException {
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'salary')]"))).click();
		driver.findElement(By.xpath("//button[contains(text(),'Export')]")).click();
		Thread.sleep(5000);
    	File file = new File("C:\\Users\\91934\\Downloads\\salaries.csv");
    	Assert.assertEquals(file.exists(), true,
    	"Excel file was not downloaded!");
	}
	@Test(priority = 7, dependsOnMethods = "adsalary")
	public void adtask() throws InterruptedException {
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'tasks')]"))).click();
		WebElement drops = wait.until(
				ExpectedConditions.visibilityOfElementLocated(
						By.xpath("//select[contains(@class,'w-full px-3')]")
						)
				);
		Select sells = new Select(drops);
		sells.selectByValue("6");
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Frontend");
		driver.findElement(By.xpath("//textarea[contains(@class,'w-full')]")).sendKeys("Develope a home page");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		WebElement popup = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(
	                By.xpath("//span[contains(text(),'Task assigned successfully')]")
	            )
	        );
	        String actual = popup.getText();
	        String expected = "Task assigned successfully";
	        Assert.assertEquals(actual, expected);
		driver.findElement(By.xpath("//button[contains(text(),'Export')]")).click();
		Thread.sleep(5000);
    	File file = new File("C:\\Users\\91934\\Downloads\\tasks.csv");
    	Assert.assertEquals(file.exists(), true,
    	"Excel file was not downloaded!");
		
	}
	@Test(priority = 8, dependsOnMethods = "adtask")
	public void adfeed() throws InterruptedException {
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'feedback')]"))).click();
        driver.findElement(By.xpath("//button[contains(text(),'Export')]")).click();
        Thread.sleep(5000);
    	File file = new File("C:\\Users\\91934\\Downloads\\feedback.csv");
    	Assert.assertEquals(file.exists(), true,
    	"Excel file was not downloaded!");
	}
	@Test(priority = 9, dependsOnMethods = "adfeed")
	public void adprofile() {
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'profile')]"))).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[contains(@placeholder,'Enter')]"))).sendKeys("trump");
        driver.findElement(By.xpath("//input[contains(@placeholder,'blank')]")).sendKeys("trump@123");
        driver.findElement(By.xpath("//input[contains(@placeholder,'Repeat')]")).sendKeys("trump@123");
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'Save')]"))).click();
        WebElement popup = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(
	                By.xpath("//span[contains(text(),'Profile')]")
	            )
	        );
	        String actual = popup.getText();
	        String expected = "Profile updated successfully";
	        Assert.assertEquals(actual, expected);
    }
	 @Test(priority = 10, dependsOnMethods="adprofile")
	    public void logout() {
	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'Logout')]"))).click();
	        String actual = driver.getCurrentUrl();
	        String expected = "https://employee-worktrack-5lmu.vercel.app/admin";
	        Assert.assertEquals(actual, expected);
	    }
	@AfterTest
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}