

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;


public class Screenshot {

		public static void main(String[] args) throws IOException, AWTException {
			WebDriverManager.edgedriver().setup();
			WebDriver driver=new EdgeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(2,TimeUnit.SECONDS);
			driver.get("https://www.taskrabbit.com/");
			driver.manage().timeouts().implicitlyWait(2,TimeUnit.SECONDS);
			driver.findElement(By.id("home-search-bar")).sendKeys("tv");
			Robot rc=new Robot();
			rc.keyPress(KeyEvent.VK_ENTER);
			rc.keyRelease(KeyEvent.VK_ENTER);
			TakesScreenshot tk=(TakesScreenshot)driver;
			File src=tk.getScreenshotAs(OutputType.FILE);
			File dest=new File("C:\\Users\\venka\\OneDrive\\Documents\\Venkateswaran ANUDIP\\Tkauto\\Screenshot\\2.png");
			FileUtils.copyFile(src, dest);
			driver.quit();
		}

}
