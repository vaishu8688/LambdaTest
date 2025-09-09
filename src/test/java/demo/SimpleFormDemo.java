package demo;

import java.lang.reflect.Method;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
//import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.ITestContext;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Test
public class SimpleFormDemo {

		private RemoteWebDriver driver;

		@SuppressWarnings("deprecation")
		@BeforeMethod
		public void setup(Method m, ITestContext ctx) throws MalformedURLException {
			String username = "vaishnavirameshsuryawanshi";
			String authkey = "LT_oa65woq8sOMUvAUIEq7e7m5lAkJw2HzZ4bQbBHAwlKjpUVq";
			String hub = "@hub.lambdatest.com/wd/hub";

			DesiredCapabilities caps = new DesiredCapabilities();
			caps.setCapability("browserName", "Chrome");
			caps.setCapability("browserVersion", "140");		
			Map<String, Object> ltOptions = new HashMap<>();;
			ltOptions.put("user", "vaishnavirameshsuryawanshi");
		    ltOptions.put("accessKey", "LT_oa65woq8sOMUvAUIEq7e7m5lAkJw2HzZ4bQbBHAwlKjpUVq");
		    ltOptions.put("build", "Vaishu_SimpleFormDemo");
		    ltOptions.put("name", this.getClass().getName());
		    ltOptions.put("platformName", "Windows 10"); 
		    ltOptions.put("seCdp", true);
		    ltOptions.put("selenium_version", "4.23.0");
		    ltOptions.put("project", "VaishuTest");
		    ltOptions.put("w3c", true);
		    ltOptions.put("plugin", "java-java");
		    caps.setCapability("LT:Options", ltOptions);

			driver = new RemoteWebDriver(new URL("https://" + username + ":" + authkey + hub), caps);

		}
		
	public void TestScenario1() throws InterruptedException {

			driver.get("https://www.lambdatest.com/selenium-playground/");
			driver.manage().window().maximize();
			Thread.sleep(2000);
			
			try {
          
            driver.get("https://www.lambdatest.com/selenium-playground");
            driver.findElement(By.linkText("Simple Form Demo")).click();

            
            if (!driver.getCurrentUrl().contains("simple-form-demo")) {
                System.out.println("URL is incorrect. Test failed.");
                return;
            }
           
            String testMessage = "Welcome to LambdaTest!";
            WebElement messageBox = driver.findElement(By.id("user-message"));
            messageBox.sendKeys(testMessage);
            
            driver.findElement(By.id("showInput")).click();
            
            WebElement displayed = driver.findElement(By.id("message"));
            String output = displayed.getText();

            if (output.equals(testMessage)) {
                System.out.println("✅ Test Passed: Message displayed correctly.");
            } else {
                System.out.println("❌ Test Failed: Message mismatch.");
            }

        } finally {
           
            driver.quit();
        }

		}
}

