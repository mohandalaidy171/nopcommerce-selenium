package base;

import factory.DriverFactory;
import io.qameta.allure.Allure;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import utilites.ExcelUtil;

import java.io.ByteArrayInputStream;

public class BaseTest {

    public static WebDriver driver;
    public String host;
    ExcelUtil excel = new ExcelUtil("src/test/resources/testdata.xlsx");
   public ExcelUtil excel2 = new ExcelUtil("src/test/resources/testdata.xlsx");

    @BeforeSuite
    public void setup() {
        DriverFactory driverFactory = new DriverFactory();
        driver = driverFactory.initWebDriver();
        host = excel.getCellData("config", 0, 1);
        driver.get(host);
    }
    @AfterMethod
    public void tearDown(ITestResult result) {
        if (ITestResult.FAILURE == result.getStatus()) {
            TakesScreenshot ts = (TakesScreenshot) driver;
            byte[] screenshot = ts.getScreenshotAs(OutputType.BYTES);
            Allure.addAttachment("Failure Screenshot", new ByteArrayInputStream(screenshot));
            Throwable error = result.getThrowable();
            if (error != null) {
                Allure.addAttachment("Error Message", error.getMessage());
            }
    }}

    @AfterSuite
    public void teraDown() {
        if (driver != null) {
//            driver.quit();
            System.out.println("✅ Driver has been closed after the test suite.");
        }
    }
}
