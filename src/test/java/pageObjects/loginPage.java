package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class loginPage {
	 WebDriver driver;

	    public loginPage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    @FindBy(id = "formEmail")
	    private WebElement user_id_textfield;

	    @FindBy(name = "password")
	    private WebElement password_textfield;

	    @FindBy(className = "login-button")
	    private WebElement login_button;

	    @FindBy( css = ".password-visibility-toggle")
	    private WebElement password_visibility_toggle;

	    public void setUserId(String username) {
	        driver.findElement(By.id("formEmail")).sendKeys(username);
	    }

	    public void setPassword(String password) {
	        driver.findElement(By.id("formPassword")).sendKeys(password);
	    }
        public void clearPassword() {
        	driver.findElement(By.id("formPassword")).clear();	
        }
	    public void clickLoginButton() {
	        driver.findElement(By.className("login-button")).click();
	    }

	    public void togglePasswordVisibility() {
	        driver.findElement(By.className("passowrd-visible")).click();
	    }

	    public void printPasswordValue() {
	        String value = driver.findElement(By.id("formPassword")).getAttribute("value");
	        System.out.println("Password field value: " + value);
	    }
}
