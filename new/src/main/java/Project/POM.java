package Project;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class POM {

	@FindBy (partialLinkText = "register" )
	public static WebElement reg ;

	@FindBy (id="personalaccount-radio")
	public static WebElement personal ;

	@FindBy (xpath="//a[contains(text(),'Use email')]")
	public static List<WebElement> emailclick;

	@FindBy (name="firstname")
	public static WebElement firstname1;

	@FindBy (id="lastname")
	public static WebElement lastname;

	@FindBy (id="Email")
	public static WebElement email;

	@FindBy (id="password")
	public static WebElement pass;

	@FindBy (id="EMAIL_REG_FORM_SUBMIT")
	public static WebElement sumbit;

	@FindBy(xpath = "//span[contains(@class,'country-dropdown')]")
	public static WebElement drop;

	@FindBy(xpath = "//span[contains(text(),'India')]")
	public static WebElement indiaOption;

	@FindBy(id = "phoneCountry")
	public static WebElement phonenumber;

	@FindBy(id = "SEND_AUTH_CODE")
	public static WebElement otpcode;

	@FindBy(id = "passkeys-cancel-btn")
	public static WebElement otpbtn;


	@FindBy (xpath="//button[@class=\"gh-flyout__target gh-flyout__target--left\"]")
	public static WebElement signhover;

	@FindBy (xpath="//li[@class=\"gh-identity-signed-in__link\"]//a[text()='Account settings']")
	public static WebElement accountsetings;

	@FindBy (id="country")
	public static WebElement country;

	@FindBy (id="address1")
	public static WebElement address;

	@FindBy (id="city")
	public static WebElement city;

	@FindBy (id="zip")
	public static WebElement zip;
	
	@FindBy (id="state")
	public static WebElement state;
	
	@FindBy (xpath="//button[@name=\'FPA_UPGRADE_FORM_SUBMIT\']")
	public static WebElement accountbtn;

	@FindBy (xpath="//button[@class=\"gh-flyout__target gh-flyout__target--left\"]")
	public static WebElement signouthover;

	@FindBy (xpath="//a[text()='Sign out']")
	public static WebElement signoutbtn;

	@FindBy (xpath="//a[text()='Sign in']")
	public static WebElement signinbtn;

	@FindBy(xpath = "//input[@type='password']")
	public static WebElement passwordInput;


	@FindBy (id="signin-continue-btn")
	public static WebElement signinbtn1;

	@FindBy (id="add-passkey-btn")
	public static WebElement againsignbtn2;

	@FindBy (id="passkeys-success-btn")
	public static WebElement succefullylogin;
	
	@FindBy(xpath="//span[@class='gh-categories__title']")
	public static WebElement category;

	@FindBy(xpath="//a[text()='Cell Phones, Smart Watches & Accessories']")
	public static WebElement accessories;

	@FindBy(id="gh-ac")
	public static WebElement searchInput;
	
	@FindBy(xpath ="//span[text()='Apple iPhone 13 A2482 128 GB Midnight TracFone Excellent']")
	public static WebElement iphone13Product;
	
	@FindBy(id = "atcBtn_btn_1")
	public static  WebElement addToCartBtn;
	
	@FindBy(xpath = "//a[.//span[text()='See in cart']]")
	public  static WebElement seeInCartBtn;
	
	@FindBy(xpath = "//span[contains(@class,'gh-cart__icon')]")
	public static WebElement cartIcon;
	//span[contains(@class,'gh-cart__icon')]
	
	
	



































}
