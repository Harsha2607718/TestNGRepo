package testscript;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class JavaScriptExecutor extends Base {

	@Test
	public void javaScriptExecutor() {
		driver.navigate().to("https://selenium.qabible.in/simple-form-demo.php");
		JavascriptExecutor js = (JavascriptExecutor) driver;
		//js.executeScript("arguments[0].value='value';", webelement name); syntax
		//js.executeScript("arguments[0].click();", webelementname); syntax
		WebElement messageinput=driver.findElement(By.xpath("//input[@id='single-input-field']"));
		//messageinput.sendKeys("Welcome");
		js.executeScript("arguments[0].value='Welcome';", messageinput); //1st parameter-javascript,2nd parameter-web element name
		WebElement showmessagebutton=driver.findElement(By.xpath("//button[@id='button-one']"));
		//showmessagebutton.click();
		js.executeScript("arguments[0].click();", showmessagebutton);
	}
	
	@Test
	public void scroll() {
		driver.navigate().to("https://selenium.qabible.in/simple-form-demo.php");
		JavascriptExecutor js = (JavascriptExecutor) driver;
		//js.executeScript("window.scrollBy(0,150)","");//0=x axis,150=y axis; will scroll in pixel
		//js.executeScript("window.scrollBy(0,-150)", "");//-150 is to scroll up
		js.executeScript("window.scrollBy(0,document.body.scrollHeight)", "");
		
	}
}
