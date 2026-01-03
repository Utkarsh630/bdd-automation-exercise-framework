package utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class DriverManager {
    private static final Logger LOGGER = LogManager.getLogger(DriverManager.class);
    private static final ThreadLocal< WebDriver > driver = new ThreadLocal<>();

    public static WebDriver getDriver() {
        if(driver.get() == null){
            initializeDriver();
        }
        return driver.get();
    }

    private static void initializeDriver() {
        String browser = ConfigReader.get("browser", "chrome");
        boolean headless = Boolean.parseBoolean(ConfigReader.get ( "headless", "false" ));

        LOGGER.info("Initializing {} browser (headless: {})", browser, headless);

        switch (browser.toLowerCase ()){
            case "firefox":
                FirefoxOptions firefoxOptions = new FirefoxOptions();
                if(headless) {
                    firefoxOptions.addArguments ( "--headless" );
                }
                    driver.set ( new FirefoxDriver (  firefoxOptions ) );
                    break;
            case "chrome":
            default:
                    ChromeOptions chromeOptions = new ChromeOptions();
                        if(headless) {
                            chromeOptions.addArguments ( "--headless" );
                            chromeOptions.addArguments ( "--disable-notification" );
                            chromeOptions.addArguments ( "--start-maximized" );

                            chromeOptions.setExperimentalOption ( "excludeSwitches", new String[]{"enable-automation"} );

                            Map<String, Object> prefs = new HashMap <String, Object> ();
                            prefs.put ( "credentials_enable_service", false );
                            prefs.put("profile.password_manager_enabled", true);
                            chromeOptions.setExperimentalOption ( "prefs", prefs );

                            driver.set ( new ChromeDriver ( chromeOptions ) );

                            break;
                        }

                }
        WebDriver webDriver = driver.get ();
        webDriver.manage().window().maximize();

    }

    public static void quitDriver() {
        if(driver.get() != null){
            LOGGER.info("Quitting driver");
            driver.get().quit();
            driver.remove ();
        }
    }



}
