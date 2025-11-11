
package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.apache.commons.text.RandomStringGenerator;

public class AccountRegistrationPage extends BasePage {

    public AccountRegistrationPage(WebDriver driver) {
        super(driver);
    }


    @FindBy(xpath = "//input[@id='input-firstname']")
    WebElement txtFirstname;
    @FindBy(xpath = "//input[@id='input-lastname']")
    WebElement txtLasttname;
    @FindBy(xpath = "//input[@id='input-email']")
    WebElement txtEmail;
    @FindBy(xpath = "//input[@id='input-telephone']")
    WebElement txtTelephone;
    @FindBy(xpath = "//input[@id='input-password']")
    WebElement txtPassword;


    @FindBy(xpath = "//input[@id='input-confirm']")
    WebElement txtConfirmPassword;
    @FindBy(xpath = "//input[@name='agree']")
    WebElement chkdPolicy;
    @FindBy(xpath = "//input[@value='Continue']")
    WebElement btnContinue;
    @FindBy(xpath = "//h1[normalize-space()='Your Account Has Been Created!']")
    WebElement msgConfirmation;


    // methods for registration


       public void setFirstName(String fname) {
        txtFirstname.sendKeys(fname);
        }
       public void setLastName(String lname) {
        txtLasttname.sendKeys(lname);
        }
        public void setEmail(String email) {
        txtEmail.sendKeys(email);
        }
        public void setTelephone(String telephone) {
        txtTelephone.sendKeys(telephone);
        }
        public void setPassword(String password) {
        txtPassword.sendKeys(password);

        }
        public void setConfirmPassword(String confirmPassword){

            txtConfirmPassword.sendKeys(confirmPassword);
        }
        public void acceptPrivacyPolicy() {
            chkdPolicy.click();
        }
        public void clickContinue() {
            btnContinue.click();

        }

        /*txtFirstname.sendKeys(genRandomString().toUpperCase());
        txtLasttname.sendKeys(genRandomString().toUpperCase());
        txtEmail.sendKeys(genRandomString() + "@gmail.com");
        txtTelephone.sendKeys(genRandomNumber());
        String password = genRandomAlphaNumeric();
        txtPassword.sendKeys(password);
        txtConfirmPassword.sendKeys(password);
        chkdPolicy.click();
        btnContinue.click();*/


    // method for confirmation
    public String getConfirmationMsg() {
        try {
            return (msgConfirmation.getText());
        } catch (Exception e) {
            return (e.getMessage());
        }
    }



}

