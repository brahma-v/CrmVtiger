package genericUtility;



import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import objectRepository.LoginPage;

public class BaseClass {

    public WebDriver driver;
    public FileUtility fUtil = new FileUtility();
   public WebDriverUtility wUtil=new WebDriverUtility();
    public ExcelUtility eUtil=new ExcelUtility();
    

    @BeforeClass
    public void configBC() throws Throwable {

        String URL = fUtil.getDataFromPropertye("url");
        String USERNAME = fUtil.getDataFromPropertye("username");
        String PASSWORD = fUtil.getDataFromPropertye("password");

        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get(URL);

        LoginPage lp = new LoginPage(driver);
        lp.loginToVtiger(USERNAME, PASSWORD);
    }

    @AfterClass
    public void configAC() {
        driver.quit();
    }
}

