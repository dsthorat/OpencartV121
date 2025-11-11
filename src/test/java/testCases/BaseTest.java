package testCases;

import org.apache.commons.io.FileUtils;
import org.apache.commons.text.RandomStringGenerator;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Properties;

public class BaseTest {

    public static WebDriver driver;
    public  Properties conpro;
    public Logger logger;

    @BeforeClass(groups = {"Sanity","Regression","Master"})
    @Parameters({"os","browser"})
    public void setUp( String os,String br) throws IOException {


        //loading config properties
        conpro = new Properties();
        conpro.load(new FileInputStream("./src//test//resources//config.properties"));

        logger= LogManager.getLogger(this.getClass());

        //for grid execution
         if(conpro.getProperty("execution_env").equalsIgnoreCase("remote"))
        {
            DesiredCapabilities cap = new DesiredCapabilities();
            //os
            if (os.equalsIgnoreCase("windows")) {
                cap.setPlatform(Platform.WIN11);
            } else if (os.equalsIgnoreCase("mac")) {
                cap.setPlatform(Platform.MAC);
            } else if (os.equalsIgnoreCase("linux")) {
                cap.setPlatform(Platform.LINUX);
            }else {
                System.out.println("Please provide correct os value");
                return;
            }
            //browser
            switch (br.toLowerCase()) {
                case "chrome":
                    cap.setBrowserName("chrome");
                    break;
                case "firefox":
                    cap.setBrowserName("firefox");
                    break;
                case "edge":
                    cap.setBrowserName("edge");
                    break;
                default:
                    System.out.println("Please provide valid browser value");
                    return;
            }
            driver = new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"), cap);

            /* System.out.println("Executing on Remote Machine on OS: "+os);
            logger.info("Executing on Remote Machine on OS: "+os);*/
        }
         else if (conpro.getProperty("execution_env").equalsIgnoreCase("local"))
        {
            switch(br.toLowerCase())
            {
                case "chrome":
                    driver=new ChromeDriver();
                    break;
                case "firefox":
                    driver=new FirefoxDriver();
                    break;
                case "edge":
                    driver=new EdgeDriver();
                    break;
                default:
                    System.out.println("Please provide valid browser value");
                    return;
            }
        }
         else
         {
             System.out.println("Please provide execution environment value either local or remote");
             return;
         }

        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        logger.info("**********Launching Browser**********");
        driver.get(conpro.getProperty("appURL"));


    }
    @AfterClass(groups = {"Sanity","Regression","Master"})
    public void tearDown()
    {
        driver.quit();
    }


    // random data generation
    public String genRandomString() {
        RandomStringGenerator generator = new RandomStringGenerator.Builder()
                .withinRange('a', 'z')   // lowercase only
                .get();
        return generator.generate(5);
    }

    // method for random number generation
    public String genRandomNumber() {
        RandomStringGenerator generator = new RandomStringGenerator.Builder()
                .withinRange('0', '9')   // digits only
                .get();
        return generator.generate(10);
    }

    // method for random alphanumeric generation for password
    public String genRandomAlphaNumeric() {
        RandomStringGenerator generator = new RandomStringGenerator.Builder()
                .withinRange('0', 'z')   // digits and lowercase letters
                .filteredBy(c -> (c <= '9' || c >= 'a')) // filter out non-alphanumeric characters
                .get();
        return generator.generate(10);

    }

    //method for captureScrren
  public String captureScreen(String tname) throws IOException {
      String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new java.util.Date());

      TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
      File source = takesScreenshot.getScreenshotAs(OutputType.FILE);

      String destination = System.getProperty("user.dir") + "/screenshots/" + tname + "_" + timeStamp + ".png";
      File finalDestination = new File(destination);

      FileUtils.copyFile(source, finalDestination);
      return destination;

  }



}
