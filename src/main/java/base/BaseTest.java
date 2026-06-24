package base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
	protected WebDriver driver = new ChromeDriver();
	String driverPath = "C:\\Users\\HP\\OneDrive\\UnCode_Selenium\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe";
	@BeforeMethod
	void startTest() {
		driver.get("https://www.tranktechnologies.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		System.out.println("===Started===");
	}
	@AfterMethod
	void closeTest() {
		driver.quit();
		System.out.println("===Completed==");
	}
}
