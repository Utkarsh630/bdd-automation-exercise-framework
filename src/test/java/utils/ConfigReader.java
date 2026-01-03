package utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import pages.LoginPage;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

    private static final Logger LOGGER = LogManager.getLogger( ConfigReader.class);
    private static final Properties prop = new Properties();

    static {
        loadProperties ();
    }

    private static void loadProperties(){
        String configFile = "config/" + System.getProperty("env") + ".properties";
        try(InputStream input = ConfigReader.class.getClassLoader ().getResourceAsStream ( configFile )) {

            if (input != null){
                prop.load ( input );
                LOGGER.info ( "Loaded properties file: {}" , configFile );
            }else {
                LOGGER.warn ( "Configuration file not found: {}", configFile );
                loadDefaultProperties();
            }
        } catch (IOException e) {
            LOGGER.error ( "Error loading configuration file", e );
            loadDefaultProperties ();
        }
    }

    private static void loadDefaultProperties() {

        prop.setProperty ( "browser", "chrome" );
        prop.setProperty ( "baseUrl", "https://automationexercise.com" );

    }

    public static String get(String key){
        return prop.getProperty ( key );
    }

    public static String get(String key, String defaultValue) {
        return prop.getProperty ( key, defaultValue );
    }

}
