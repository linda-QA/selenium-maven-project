package com.linda.maven.utils;
import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Reporter;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

public class BaseClass {
	

	public WebDriver driver;
	public WebDriverWait wait;

	@Parameters({"url", "browser", "headless"})
	@BeforeTest
	public void initBrowser(
            @Optional String xmlUrl,
            @Optional String xmlBrowser,
            @Optional String xmlHeadless

    ) {
		// values from config
        String configUrl = PropertiesUtil.get("url");
        String configBrowser = PropertiesUtil.get("browser");
        String configHeadless = PropertiesUtil.get("headless");
        
        String finalUrl =
                (xmlUrl != null) ? xmlUrl : configUrl;

        String finalBrowser =
                (xmlBrowser != null) ? xmlBrowser : configBrowser;

        String finalHeadless =
                (xmlHeadless != null) ? xmlHeadless : configHeadless;

        boolean isHeadless =
                finalHeadless.equalsIgnoreCase("true");

        // ===== Chrome =====
        if (finalBrowser.equalsIgnoreCase("chrome")) {
            ChromeOptions options = new ChromeOptions();

            if (isHeadless) {
                options.addArguments("--headless=new");
                options.addArguments("--window-size=1920,1080");
            }
            driver = new ChromeDriver(options);
        }
        // ===== Edge =====
        else if (finalBrowser.equalsIgnoreCase("edge")) {
            EdgeOptions options = new EdgeOptions();
            
            if (isHeadless) {
                options.addArguments("--headless=new");
                options.addArguments("--window-size=1920,1080");
            }

            driver = new EdgeDriver(options);
        }
        // ===== Firefox =====
        else if (finalBrowser.equalsIgnoreCase("firefox")) {
            FirefoxOptions options = new FirefoxOptions();

            if (isHeadless) {
                options.addArguments("-headless");
            }

            driver = new FirefoxDriver(options);
        }
        else {
            throw new RuntimeException(
                    "Browser not supported: " + finalBrowser);
        }
        
        driver.get(finalUrl);
        Reporter.log("Browser = " + finalBrowser, true); 
        Reporter.log("Headless = " + finalHeadless, true); 
        Reporter.log("URL = " + finalUrl, true);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	}
	
	@AfterTest
	public void quitBrowser() throws InterruptedException {
		//Thread.sleep(500);
		driver.quit();
	}
}	