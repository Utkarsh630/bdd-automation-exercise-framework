package pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

import static org.apache.logging.log4j.Logger.*;

// page_url = https://automationexercise.com/
public class HomePage {

    private static Logger LOGGER = LogManager.getLogger(HomePage.class);
    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(xpath = "//a[@href='/login' and contains(text(), 'Signup / Login')]")
    private WebElement signupLoginButton;

    @FindBy(xpath = "//img[@alt='demo website for practice']")
    private WebElement homePageImage;



    public HomePage(WebDriver driver) {

        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15) );
        PageFactory.initElements(driver, this);
    }

    public Boolean isHomePageVisible(){
        try{
            LOGGER.info("Verifying home page is visible");
            wait.until ( ExpectedConditions.visibilityOf ( homePageImage ) );
            return homePageImage.isDisplayed();
        }catch (Exception e) {
            LOGGER.error("Home page is not visible: {}", e.getMessage());
            return false;
        }
    }

    public void clickSignupLoginButton(){
        LOGGER.info ( "Clicking Signup / Login Button" );
        wait.until(ExpectedConditions.elementToBeClickable ( signupLoginButton )).click ();
    }



}