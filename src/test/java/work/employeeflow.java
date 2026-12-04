package work;
import java.io.File;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class employeeflow {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeTest
    public void setup() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.get("https://employee-worktrack-5lmu.vercel.app/login");
    }
    @Test(priority=1)
    public void login() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='email']"))).sendKeys("stokes55@gmail.com");
        driver.findElement(By.xpath("//input[@name='password']")).sendKeys("stokes");
        driver.findElement(By.xpath("//button[contains(text(),'Login')]")).click();
        wait.until(ExpectedConditions.urlContains("/dashboard"));
        String actual = driver.getCurrentUrl();
        String expected = "https://employee-worktrack-5lmu.vercel.app/dashboard";
        Assert.assertEquals(actual, expected);
    }
    
    @Test(priority=2, dependsOnMethods = "login")
    public void overview() {

        wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//button[contains(text(),'overview')]"))).click();

        wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//p[contains(text(),'Office attendance')]"))).click();

        wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//span[contains(text(),'Clock In')]"))).click();

        wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//span[contains(text(),'Clock Out')]"))).click();

        WebElement popup = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//span[contains(text(),'Clock out successful')]")
            )
        );

        String actual = popup.getText().split("!")[0] + "!";
        String expected = "Clock out successful!";

        Assert.assertEquals(actual, expected);
    }
    
    @Test(priority=3, dependsOnMethods = "overview")
    public void attendance() throws InterruptedException {
    	wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'attendance')]"))).click();
    	WebElement calendar = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//input[@type='month']")
                )
        );
    	calendar.sendKeys("2026-02");
    	wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'Download Excel')]"))).click();
    	Thread.sleep(5000);
    	File file = new File("C:\\Users\\91934\\Downloads\\Monthly_Summary_2026-02.xlsx");
    	Assert.assertEquals(file.exists(), true,
    	"Excel file was not downloaded!");
    }

    @Test(priority=4, dependsOnMethods = "attendance")
    public void leave() {
    	wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'leaves')]"))).click();
    	    WebElement drop = wait.until(
    	        ExpectedConditions.visibilityOfElementLocated(
    	            By.xpath("//select[contains(@class,'rounded-lg')]")
    	        )
    	    );
    	    Select sel = new Select(drop);
    	    sel.selectByValue("sick");
    	    WebElement startDate = wait.until(
    	        ExpectedConditions.visibilityOfElementLocated(
    	            By.xpath("(//input[@type='date' and contains(@class,'w-full')])[1]")
    	        )
    	    );
    	    startDate.sendKeys("02-12-2026");
    	    WebElement endDate = wait.until(
    	        ExpectedConditions.visibilityOfElementLocated(
    	            By.xpath("(//input[@type='date' and contains(@class,'w-full')])[2]")
    	        )
    	    );
    	    endDate.sendKeys("03-12-2026");
    	    wait.until(ExpectedConditions.visibilityOfElementLocated(
    	        By.xpath("//textarea[contains(@class,'rounded-lg')]")
    	    )).sendKeys("Sick Leave");
    	    wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'Submit Leave Request')]"))).click();
    	    WebElement popup = wait.until(
    	            ExpectedConditions.visibilityOfElementLocated(
    	                By.xpath("//span[contains(text(),'Leave applied successfully')]")
    	            )
    	        );

    	        String actual = popup.getText();
    	        String expected = "Leave applied successfully";
    	        Assert.assertEquals(actual, expected);
    }
    @Test(priority = 5, dependsOnMethods="leave")
    public void salary() {
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'salary')]"))).click();
        String actual = driver.getCurrentUrl();
        String expected = "https://employee-worktrack-5lmu.vercel.app/dashboard";
        Assert.assertEquals(actual, expected);
    }
    @Test(priority = 6, dependsOnMethods="salary")
    public void task() {
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'tasks')]"))).click();
        String actual = driver.getCurrentUrl();
        String expected = "https://employee-worktrack-5lmu.vercel.app/dashboard";
        Assert.assertEquals(actual, expected);
    }
    @Test(priority = 7, dependsOnMethods="task")
    public void feedback() {
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'feedback')]"))).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//textarea[contains(@placeholder,'feedback')]"))).sendKeys("Work");
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'Submit')]"))).click();
        WebElement popup = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(
	                By.xpath("//span[contains(text(),'Feedback')]")
	            )
	        );

	        String actual = popup.getText();
	        String expected = "Feedback submitted successfully. Thank you!";
	        Assert.assertEquals(actual, expected);
    }
    @Test(priority = 8, dependsOnMethods="feedback")
    public void profile() {
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'profile')]"))).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[contains(@placeholder,'Enter')]"))).sendKeys("stokes");
        driver.findElement(By.xpath("//input[contains(@placeholder,'blank')]")).sendKeys("stokes@123");
        driver.findElement(By.xpath("//input[contains(@placeholder,'Repeat')]")).sendKeys("stokes@123");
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
    @Test(priority = 9, dependsOnMethods="profile")
    public void logout() {
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'Logout')]"))).click();
        String actual = driver.getCurrentUrl();
        String expected = "https://employee-worktrack-5lmu.vercel.app/dashboard";
        Assert.assertEquals(actual, expected);
    }
    @AfterTest
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}