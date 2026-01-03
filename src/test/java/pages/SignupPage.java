package pages;

import lombok.Data;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;

// page_url = https://automationexercise.com/signup
@Data
public class SignupPage {

    private static final Logger LOGGER = LogManager.getLogger(LoginPage.class);
    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(xpath = "//h2[contains(normalize-space(), 'Enter Account Information')]")
    private WebElement accountInformationText;

    @FindBy(xpath = "//div[@id='uniform-id_gender1']")
    private WebElement mrTitleRadioButton;

    @FindBy(xpath = "//div[@id='uniform-id_gender2']")
    private WebElement mrsTitleRadioButton;

    @FindBy(xpath = "//input[@data-qa='name']")
    private WebElement nameField;

    @FindBy(xpath = "//input[@data-qa='email']")
    private WebElement emailField;

    @FindBy(xpath = "//input[@data-qa='passwod']")
    private WebElement passwordField;

    @FindBy(id = "days")
    private WebElement daysFieldDropdown;

    @FindBy(id = "months")
    private WebElement monthsFieldDropdown;

    @FindBy(id = "years")
    private WebElement yearsFieldDropdown;

    @FindBy(id = "newsletter")
    private WebElement newsletterField;

    @FindBy(id = "optin")
    private WebElement optinOffersField;

    @FindBy(id = "first_name")
    private WebElement firstNameField;

    @FindBy(id = "last_name")
    private  WebElement lastNameField;

    @FindBy(id = "company")
    private WebElement companyField;

    @FindBy(id = "address1")
    private WebElement address1Field;

    @FindBy(id = "address2")
    private WebElement address2Field;

    @FindBy(id = "country")
    private WebElement cuntryDropdownField;

    @FindBy(id = "state")
    private WebElement stateField;

    @FindBy(id = "city")
    private WebElement cityField;

    @FindBy(id = "zipcode")
    private WebElement zipcodeField;

    @FindBy(id = "mobile_number")
    private WebElement mobileNumberField;

    @FindBy(xpath = "//button[@data-qa='create-account']")
    private WebElement createAccountButton;




    public SignupPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
}