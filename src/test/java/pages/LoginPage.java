package pages;

import lombok.Data;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

@Data
public class LoginPage {

    private static final Logger LOGGER = LogManager.getLogger(LoginPage.class);
    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(xpath = "//input[@data-qa='login-email']")
    private WebElement loginEmailField;

    @FindBy(xpath = "//input[@data-qa='login-password']")
    private WebElement loginPasswordField;

    @FindBy(xpath = "//button[@data-qa='login-button']")
    private WebElement loginButton;

    @FindBy(xpath = "//div[@class='login-form']/h2")
    private WebElement loginFormText;

    @FindBy(xpath = "//form[@action='/login']/p")
    private WebElement loginErrorMessage;

    @FindBy(xpath = "//div[@class='signup-form']/h2")
    private WebElement signUpFormText;

    @FindBy(xpath = "//input[@data-qa='signup-name']")
    private WebElement signupNameField;

    @FindBy(xpath = "//input[@data-qa='signup-email']")
    private WebElement signupEmailField;

    @FindBy(xpath = "//button[@data-qa='signup-button']")
    private WebElement signUpButton;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15) );
        PageFactory.initElements(driver, this);
    }

    public Boolean isSignupFormVisible(){
        try{
            LOGGER.info("Verifying sign up form is visible");
            return wait.until ( ExpectedConditions.visibilityOf ( signUpFormText ) ).getText ().contains ( "New User Signup" );
        } catch (Exception e) {
            LOGGER.error ("Sign up form is not visible: {}", e.getMessage () );
            return false;
        }
    }

    public void enterSignupDetails(String name, String email){
        LOGGER.info("Entering sign up details Name {}, Email {}", name, email);
        wait.until ( ExpectedConditions.visibilityOf ( signupNameField ) ).sendKeys ( name );
        signupEmailField.sendKeys ( email );
    }

    public void clickSignUpButton(){
        LOGGER.info("Clicking sign up button");
        wait.until ( ExpectedConditions.elementToBeClickable ( signUpButton ) ).click ();
    }


}