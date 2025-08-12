package TestBase;

import PageObject.HomePage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.*;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
//import java.util.logging.Logger;

public class BaseTest {

   public static WebDriver driver;
    public  Properties p;
    public Logger logger;


    @BeforeTest
   public void setUp() throws IOException {


        FileReader file=new FileReader("./src//main//resources//config.properties");
        p=new Properties();

        p.load(file);
logger= (Logger) LogManager.getLogger(this.getClass());
        driver=new EdgeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.amazon.in/");
        driver.manage().window().maximize();
    }

    @AfterTest
    public void tearDown(){
        driver.quit();

    }

}
