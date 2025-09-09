package demo;

import java.lang.reflect.Method;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.ITestContext;
//import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Test
public class DragAndDrop {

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
	    ltOptions.put("build", "Vaishu_DragAndDrop");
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

	public void TestScenario2() throws InterruptedException {

		driver.get("https://www.lambdatest.com/selenium-playground/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		  try {
				driver.get("https://www.lambdatest.com/selenium-playground/");
				driver.manage().window().maximize();
				Thread.sleep(2000);

				  Thread.sleep(200); 
				WebElement DrageAndDroplink = driver.findElement(
						By.xpath("//a[@href='https://www.lambdatest.com/selenium-playground/drag-drop-range-sliders-demo']"));
				DrageAndDroplink.click();

				Thread.sleep(1000);
				WebElement slider3 = driver.findElement(By.xpath(".//*[@id='slider3']/div/input"));
				
				Thread.sleep(1000);
				Actions move = new Actions(driver);
				Actions action = (Actions) move.dragAndDropBy(slider3, 215, 0);
				action.perform();

				WebElement Expected_Range = driver.findElement(By.xpath(".//*[@id='slider3']/div/output"));
				String Expe_range = Expected_Range.getText();
				String Actual_Range = "95";

				if (Expe_range.contains(Actual_Range)) {
					System.out.println("Range is matched");
				} else {
					System.out.println("Range is not matched!");
				}
		        }catch (Exception e) {
		            System.out.println("Test failed due to exception: " + e.getMessage());
		        } finally {
		            driver.quit();
		        }

	}
}
