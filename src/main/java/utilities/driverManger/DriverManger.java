package utilities.driverManger;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import utilities.config.LoadProperties;

import java.io.File;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class DriverManger {
    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();
    private static final String BrowserName = System.getProperty("browser", LoadProperties.BROWSER);
    private static final String URL = System.getProperty("url", LoadProperties.URL);
    private static final String downloadPath = System.getProperty("user.home") + File.separator + "Downloads";

    public static void initiation() {
        WebDriver webDriver;
        String browser = BrowserName == null ? "chrome" : BrowserName.trim();

        if (browser.equalsIgnoreCase("chrome")) {
            WebDriverManager.chromedriver().setup();
            ChromeOptions options = new ChromeOptions();
            options.setExperimentalOption("prefs", getChromePrefs(downloadPath));
            webDriver = new ChromeDriver(options);
        } else if (browser.equalsIgnoreCase("firefox")) {
            WebDriverManager.firefoxdriver().setup();
            webDriver = new FirefoxDriver();
        } else if (browser.equalsIgnoreCase("edge")) {
            WebDriverManager.edgedriver().setup();
            webDriver = new EdgeDriver();
        } else {
            throw new IllegalArgumentException("Unsupported browser name: " + browser);
        }

        webDriver.manage().window().maximize();
        webDriver.manage().deleteAllCookies();
        webDriver.get(URL);
        driver.set(webDriver);
    }

    public static WebDriver getDriver() {
        if (driver.get() == null) {
            initiation();
        }
        return driver.get();
    }

    public static String getDownloadPath() {
        return downloadPath;
    }

    private static Map<String, Object> getChromePrefs(String downloadPath) {
        File downloadDir = new File(downloadPath);
        if (!downloadDir.exists()) {
            downloadDir.mkdirs();
        }

        Map<String, Object> prefs = new HashMap<>();
        prefs.put("profile.default_content_settings.popups", 0);
        prefs.put("download.directory_upgrade", true);
        prefs.put("download.default_directory", downloadPath);
        prefs.put("download.prompt_for_download", false);
        prefs.put("credentials_enable_service", false);
        prefs.put("safebrowsing.enabled", false);
        prefs.put("profile.password_manager_enabled", false);

        return prefs;
    }

    public static void closeDriver() {
        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
        }
    }
}
