package tests;

import java.io.File;
import java.io.IOException;
import java.util.Set;

import org.apache.commons.io.FileUtils;
//import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import base.BaseTest;


public class TrankProject_Structured_Test extends BaseTest {
		
		@Test(priority=4)
		void Test4_SocialMediaIcons_Validation() throws InterruptedException, IOException {
		String[] icons = { "//a[contains(@href,'facebook')]", "//a[contains(@href,'linkedin')]",
				"//a[contains(@href,'instagram')]", "//a[contains(@href,'pinterest')]",
				"//a[contains(@href,'twitter')]", "//a[contains(@href,'youtube')]", "//a[contains(@href,'quora')]" };

		String mainPage = driver.getWindowHandle();
		for (String tempIcon : icons) {
			WebElement icon = driver.findElement(By.xpath(tempIcon));
			icon.click();
			Set<String> allPages = driver.getWindowHandles();
			for (String page : allPages) {
				if (!page.equals(mainPage)) {
					driver.switchTo().window(page);
					Thread.sleep(5000);
					String iconName = tempIcon.split("'")[1];
					TakesScreenshot fbLoginScreenshot = (TakesScreenshot) driver;
					File src = fbLoginScreenshot.getScreenshotAs(OutputType.FILE);
					File dest = new File(
							System.getProperty("user.dir") + "\\src\\com\\tasks\\Screenshots\\" + iconName + ".png");
					FileUtils.copyFile(src, dest);
					driver.close();
					driver.switchTo().window(mainPage);
				}
			}
		}
		System.out.println("*********Test 4 Completed*********");
	}
		@Test(priority=3)
		void Test3_exploreMore_whatsapp_chatWindow() throws InterruptedException {
		driver.findElement(By.xpath("//i[@class='fa fa-whatsapp']")).click();
		String mainpage = driver.getWindowHandle();
		Set<String> allPages = driver.getWindowHandles();
		for (String page : allPages) {
			if (!page.equals(mainpage)) {
				driver.switchTo().window(page);
				Thread.sleep(2000);
				driver.close();
			}
		}
		driver.switchTo().window(mainpage);
		Thread.sleep(3000);
		if (!driver.getCurrentUrl().equals("https://www.tranktechnologies.com/")) {
			driver.get("https://www.tranktechnologies.com/");
		}
		driver.findElement(By.xpath("(//a[text()='Explore More'])[1]")).click();
		driver.findElement(By.xpath("//form[@id='get_in_touch_banner']//input[@name='name']")).sendKeys("Sai");
		driver.findElement(By.xpath("//form[@id='get_in_touch_banner']//input[@name='email']"))
				.sendKeys("Sai@gmail.com");
		driver.findElement(By.xpath("//form[@id='get_in_touch_banner']//input[@name='company']")).sendKeys("Uncodemy");
		WebElement serviceDropdown = driver.findElement(By.xpath("(//select[@name='service'])[2]"));
		Select service_dd = new Select(serviceDropdown);
		service_dd.selectByVisibleText("Website Development");
		driver.findElement(By.xpath("//form[@id='get_in_touch_banner']//input[@name='phone']")).sendKeys("9999888776");
		driver.findElement(By.xpath("//form[@id='get_in_touch_banner']//textarea[@name='message']")).sendKeys("Okay");
		driver.findElement(By.xpath("(//input[@type='submit'])[2]")).click();
		System.out.println(driver.findElement(By.xpath("//h1[text()='An Error Was Encountered']")).getText());
		System.out.println(
				driver.findElement(By.xpath("//p[contains(text(),'The action you have requested')]")).getText());
		driver.navigate().back();
		driver.navigate().back();
		System.out.println("*********Test 3 Completed*********");
	}
		@Test(priority=2)
		void Test2_Header_validation() throws InterruptedException {
		// verticals
		String[] main_verticals = { "//li[@data-id='trading']", "//strong[text()='Retail and Ecommerce']",
				"//strong[text()='Healthcare']", "//strong[text()='Fintech']", "//strong[text()='Custom App']" };

		String[] trading = { "(//a[text()='Stock Trading'])[1]", "//a[text()='Paper Trading']",
				"(//a[text()='CFD Trading'])[1]",
				"(//a[normalize-space()='Trading App Development in Massachusetts'])[1]", "//a[text()='Algo Trading']",
				"(//a[normalize-space()='Custom Trading'])[1]", "(//a[text()='Web Portal Trading'])[1]" };

		String[] retailandecom = { "(//a[normalize-space()='eCommerce Website Development'])[1]",
				"//a[text()='eCommerce App Development']" };

		String[] healtcare = { "(//a[normalize-space()='Diet & Nutritions'])[1]",
				"(//a[text()='Health tracking App'])[1]" };
		String[] fintech = { "(//a[normalize-space()='Pos Software Development'])[1]", "(//a[text()='Crypto'])[1]" };
		String[] custom_app = { "(//a[normalize-space()='Desktop App Development'])[1]",
				"(//a[text()='HRM Development'])[1]", "(//a[text()='Travel'])[1]",
				"(//a[text()='Dating App Development'])[1]", "(//a[text()='CRM Development USA'])[1]",
				"(//a[text()='CRM Development'])[1]", "(//a[text()='ERP App Development'])[1]",
				"(//a[text()='E-Learning'])[1]", "(//a[text()='Real Estate'])[1]" };

		String[][] All_verticals = { trading, retailandecom, healtcare, fintech, custom_app };

		// Mouse Hover on Vertical, mouse hover on each main vertical, then click on
		// sub-vertical and then navigating to back, repeat..

		Actions a = new Actions(driver);
		System.out.println("Verticals Started...");
		for (int i = 0; i < main_verticals.length; i++) {
			for (int j = 0; j < All_verticals[i].length; j++) {
				// Step 1 - mouse hover on vertical tab
				WebElement verticals_tab = driver.findElement(By.xpath("(//a[text()='Verticals'])[1]"));
				a.moveToElement(verticals_tab).perform();
				Thread.sleep(500);

				// Step 2 - mouse hover on main_verticals
				WebElement temp_mainVertical = driver.findElement(By.xpath(main_verticals[i]));
				a.moveToElement(temp_mainVertical).perform();
				Thread.sleep(500);

				// Step 3 - clicking on the sub vertical
				WebElement temp_subVertical = driver.findElement(By.xpath(All_verticals[i][j]));
				a.moveToElement(temp_subVertical).click().perform();
				Thread.sleep(500);

				// Step 4 - Navigating to back
				driver.navigate().back();
				Thread.sleep(500);

			}
		}
		System.out.println("All Verticals are Completed...");
		// Technologies

		String[] technologies = { "//strong[text()='eCommerce Development']",
				"//strong[text()='Mobile App Development']", "//strong[text()='Artificial Intelligence']" };
		String[] ecom = { "//a[text()='Magento Development']", "(//a[text()='Codeigniter Development'])[1]",
				"(//a[text()='Big Commerce'])[1]", "(//a[text()='CS-Cart Development'])[1]",
				"(//a[normalize-space()='Nop Commerce'])[1]", "(//a[text()='Laravel Development'])[1]",
				"(//a[text()='Drupal Development'])[1]", "(//a[text()='Joomla Development'])[1]",
				"(//a[text()='Express JS Development'])[1]", "(//a[text()='Opencart Development'])[1]",
				"(//a[text()='WordPress Development'])[1]", "(//a[text()='Shopify Development'])[1]",
				"(//a[text()='Node JS Development'])[1]", "(//a[text()='Woo Commerce'])[1]",
				"(//a[text()='Prestashop Development'])[1]", "(//a[text()='Wix Development'])[1]",
				"(//a[text()='React JS Development'])[1]" };
		String[] mobile_app_dev = { "//a[contains(text(),'React Native Mobile')]",
				"(//a[contains(text(),'Xamarin Mobile App')])[1]", "(//a[contains(text(),'Flutter Mobile App')])[1]",
				"(//a[contains(text(),'Swift App')])[1]", "(//a[contains(text(),'Enterprise Mobile App')])[1]",
				"(//a[contains(text(),'Kotlin Mobile App')])[1]", "(//a[contains(text(),'Ionic App')])[1]",
				"(//a[contains(text(),'Appointment Booking')])[1]" };
		String[] ai = {};

		String[][] All_technologies = { ecom, mobile_app_dev, ai };
		System.out.println("Technologies started...");
		for (int i = 0; i < technologies.length; i++) {
			for (int j = 0; j < All_technologies[i].length; j++) {
				// Step 1 - mouse hover on technologies tab
				WebElement Technologies = driver.findElement(By.xpath("(//a[text()='Technologies'])[1]"));
				a.moveToElement(Technologies).perform();

				// Step 2 - mouse hover on main_technologies
				WebElement temp_main_tech = driver.findElement(By.xpath(technologies[i]));
				a.moveToElement(temp_main_tech).perform();

				// Step 3 - clicking on sub technology
				WebElement temp_sub_tech = driver.findElement(By.xpath(All_technologies[i][j]));
				a.moveToElement(temp_sub_tech).click().perform();

				// Step 4 - Navigate to back
				driver.navigate().back();
			}
		}
		System.out.println("All Technologies are Completed...");
		driver.findElement(By.xpath("(//a[text()='About us'])[1]")).click();
		System.out.println("About us Button Clicked...");
		driver.navigate().back();
		driver.findElement(By.xpath("(//a[text()='Blog'])[1]")).click();

		String[] categories = { "//div[@class='cat-grid-box']//a[text()='App Development']",
				"//div[@class='cat-grid-box']//a[text()='Artificial Intelligence']",
				"//div[@class='cat-grid-box']//a[text()='Content Marketing']",
				"//div[@class='cat-grid-box']//a[text()='CRM Development']",
				"//div[@class='cat-grid-box']//a[text()='Digital Marketing']",
				"//div[@class='cat-grid-box']//a[text()='ECommerce Development']",
				"//div[@class='cat-grid-box']//a[text()='Email Marketing']",
				"//div[@class='cat-grid-box']//a[text()='Graphic Design']",
				"//div[@class='cat-grid-box']//a[text()='Software & IT Company']",
				"//div[@class='cat-grid-box']//a[text()='Software Development']",
				"//div[@class='cat-grid-box']//a[text()='UI UX Design']",
				"//div[@class='cat-grid-box']//a[text()='Web Development']" };
		for (String temp_category : categories) {
			WebElement category = driver.findElement(By.xpath(temp_category));
			category.click();
			driver.navigate().back();
		}
		driver.navigate().back();
		driver.findElement(By.xpath("(//a[text()='Contact us'])[1]")).click();
//		FormFill();
		driver.navigate().back();
		driver.findElement(By.xpath("//a[text()='Portfolio']")).click();
		driver.navigate().back();
		System.out.println("*********Test 2 Completed*********");

	}
		@Test(priority=1)
		void Test1() throws InterruptedException {
		// Logo
		System.out.println(driver.getCurrentUrl());
		WebElement logo = driver.findElement(By.xpath("(//img[@alt='Trank Technologies'])[1]"));
		System.out.println("Logo Displayed : " + logo.isDisplayed());
		// Get a Free Quote
//		FormFill();
		driver.navigate().refresh();
		// Country Drop-down at top right
		WebElement country = driver.findElement(By.xpath("//select[@id='countrySelector']"));
		Select country_dropdown = new Select(country);
		country_dropdown.selectByIndex(1);
		// Contact us
		driver.findElement(By.xpath("//a[text()='Contact Us']")).click();
		// Window handles of Contact us tab
		String mainPage = driver.getWindowHandle();
		Set<String> all_pages = driver.getWindowHandles();
		for (String temp_page : all_pages) {
			if (!temp_page.equals(mainPage)) {
				driver.switchTo().window(temp_page);
//				FormFill();
				driver.close();
				driver.switchTo().window(mainPage);
				driver.navigate().refresh();
			}

		}
		System.out.println("*********Test 1 Completed*********");
	}
//		@Test
//		void FormFill() throws InterruptedException {
//		WebElement quote = driver.findElement(By.xpath("//div[@class='cm-header-cta']/a[text()='Get a Free Quote']"));
//		quote.click();
//		driver.findElement(By.xpath("//form[@id='get_in_touch']//input[@name='name']")).sendKeys("Sai Narasimha");
//		driver.findElement(By.xpath("//form[@id='get_in_touch']//input[@name='email']")).sendKeys("sain3596@gmail.com");
//		driver.findElement(By.xpath("//form[@id='get_in_touch']//button[@id='send_career_otp']")).click();
//		Alert alert = driver.switchTo().alert();
//		Thread.sleep(2000);
//		alert.accept();
//		driver.findElement(By.xpath("//form[@id='get_in_touch']//input[@name='company']")).sendKeys("Uncodemy");
//		WebElement service = driver.findElement(By.xpath("//select[@class='form-control' and @name='service']"));
//		Select service_dropDown = new Select(service);
//		service_dropDown.selectByVisibleText("Web Development");
//		driver.findElement(By.xpath("//input[@name='phone']")).sendKeys("9999888776");
//		driver.findElement(By.xpath("//*[@name='message']")).sendKeys("Acknowledged");
//		driver.findElement(By.xpath("(//input[@type='submit'])[1]")).click();
//	}
}
