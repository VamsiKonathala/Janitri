package JanitriLoginPage;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import pageObjects.loginPage;

public class logintests extends BaseTest{
	@Test(priority = 1)
    public void testLoginButtonDisabledWhenFieldsAreEmpty() {
        WebDriverWait wait = new WebDriverWait(driver, 10);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("formEmail")));

        loginPage lp = new loginPage(driver);
        lp.setUserId("");
        lp.setPassword("");

        WebElement loginBtn = driver.findElement(By.className("login-button"));
        boolean isEnabled = loginBtn.isEnabled();
        System.out.println("Login button enabled: " + isEnabled);
        
      
    }   

    @Test(priority = 2)
    public void testPasswordMaskedButton()  {
        WebDriverWait wait = new WebDriverWait(driver, 10);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("formEmail")));

        loginPage lp = new loginPage(driver);
        lp.setPassword("abc123");

        try {
            lp.togglePasswordVisibility();
            lp.printPasswordValue();
            lp.togglePasswordVisibility();
            lp.clearPassword();
            lp.printPasswordValue();
        } catch (AssertionError ae) {
            System.err.println(ae.getMessage());
            throw ae;
        }
    }

    @Test(priority = 3)
    public void testInvalidLoginShowsErrorMessage() throws IOException {
        WebDriverWait wait = new WebDriverWait(driver, 10);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("formEmail")));

        loginPage lp = new loginPage(driver);
        lp.setUserId("123");
        lp.setPassword("abc");
  
        lp.clickLoginButton();

        WebElement errormsg1 = driver.findElement(By.xpath("//p[@class='normal-text']"));
        String actualMessage1 = errormsg1.getText();
        System.out.println("Error message displayed: " + actualMessage1);
       
        TakesScreenshot ts = (TakesScreenshot) driver;
        File srcfile = ts.getScreenshotAs(OutputType.FILE);
        File destDir = new File(System.getProperty("user.dir") + "/screenshots");
        if (!destDir.exists()) destDir.mkdir();

        String timestamp = String.valueOf(System.currentTimeMillis());
        File destfile = new File(destDir, "loginpage_" + timestamp + ".png");
        FileUtils.copyFile(srcfile, destfile);
    }
}
