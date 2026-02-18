package Project;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class site {

	WebDriver driver;
	WebDriverWait wait ;
	Select select ;
	Actions actions;						

	@BeforeClass
	@Parameters("url")
	public void browers(String url) {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
		driver.get(url);
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	}

		@Test(priority = 1)
		public void dashboard1() {
			PageFactory.initElements(driver,POM.class);
			wait.until(ExpectedConditions.elementToBeClickable(
					POM.reg)).click();
	
			WebElement personalBtn = wait.until(
					ExpectedConditions.elementToBeClickable(
							POM.personal));
			personalBtn.click();
	
			if (!POM.emailclick.isEmpty()) {
				POM.emailclick.get(0).click();
			}
		}
	
		@Test(priority = 2)
		@Parameters({"firstname1n","lastname1l","enteremail","enterpassword"})
		public void filling(String firstname1n , String lastname1l ,String enteremail , String enterpassword ) {
	
			POM.firstname1.sendKeys(firstname1n);
			POM.lastname.sendKeys(lastname1l);
			POM.email.sendKeys(enteremail);
			POM.pass.sendKeys(enterpassword);
			wait.until(ExpectedConditions.elementToBeClickable(POM.sumbit)).click();
		}
		@Test(priority = 3)
		@Parameters("enterphonenumber")
		public void phonenumber(String enterphonenumber) throws InterruptedException {
	
		   
		    wait.until(ExpectedConditions.elementToBeClickable(POM.drop)).click();
	
		    
		    wait.until(ExpectedConditions.elementToBeClickable(POM.indiaOption)).click();
	
		  
		    wait.until(ExpectedConditions.visibilityOf(POM.phonenumber)).clear();
		    POM.phonenumber.sendKeys(enterphonenumber);
	
		 
		    wait.until(ExpectedConditions.elementToBeClickable(POM.otpcode)).click();
		    Thread.sleep(20000);
	
		   
		    try {
		        wait.until(ExpectedConditions.elementToBeClickable(POM.otpbtn)).click();
		        System.out.println("Popup clicked");
		    } catch (Exception e) {
		        System.out.println("Popup not shown — continuing");
		    }
		}
	
		@Test(priority = 4)
		public void dashboard() {
	
		    WebElement hover = wait.until(
		        ExpectedConditions.elementToBeClickable(POM.signhover)
		    );
	
		    Actions actions = new Actions(driver);
		    actions.moveToElement(hover).perform();
	
		    WebElement account = wait.until(
		        ExpectedConditions.elementToBeClickable(POM.accountsetings)
		    );
	
		    account.click();
		}
		@Test(priority=5)
		@Parameters({"enteraddress","entercity","enterzip"})
		public void accountsetting (String enteraddress , String entercity , String enterzip) {
			POM.country.click();
			select = new Select(driver.findElement(By.id("country")));
			select.selectByVisibleText("India"); 
			POM.address.sendKeys(enteraddress); 
			POM.city.sendKeys("entercity");
			select = new Select(POM.state);
			select.selectByVisibleText("Tamil Nadu"); 
			POM.zip.sendKeys(enterzip);
			POM.accountbtn.click();
	
		}

	@Test(priority = 6)
	@Parameters("enterinputtext")
	public void categorys(String enterinputtext) {

		PageFactory.initElements(driver, POM.class);

		wait.until(ExpectedConditions.elementToBeClickable(POM.category)).click();
		wait.until(ExpectedConditions.elementToBeClickable(POM.accessories)).click();

		WebElement searchInput = wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.id("gh-ac")));
		searchInput.clear();
		searchInput.sendKeys(enterinputtext);

		wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//span[text()='Search']"))).click();

		String mainWindow = driver.getWindowHandle();

		wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//span[contains(text(),'Apple iPhone 13 128GB')]"))).click();

		wait.until(driver -> driver.getWindowHandles().size() > 1);

		for (String window : driver.getWindowHandles()) {
			if (!window.equals(mainWindow)) {
				driver.switchTo().window(window);
				break;
			}
		}

		wait.until(ExpectedConditions.elementToBeClickable(
				By.id("atcBtn_btn_1"))).click();

		wait.until(ExpectedConditions.visibilityOfElementLocated(
				By.xpath("//*[contains(text(),'Added to cart')]")));

	}






}
