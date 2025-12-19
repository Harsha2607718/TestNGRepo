package testscript;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class FileUpload extends Base {
	
	@Test
	public void fileUploadUsingSendKeys() {
		System.out.println("File Upload");
		driver.navigate().to("https://the-internet.herokuapp.com/upload");
		WebElement choosefile=driver.findElement(By.xpath("//input[@id='file-upload']"));
		choosefile.sendKeys("D:\\Manual Testing\\text1.txt");
		WebElement uploadbutton=driver.findElement(By.xpath("//input[@id='file-submit']"));
		uploadbutton.click();
	}
	
	@Test
	public void fileUploadUsingRobotClass() throws AWTException {
		driver.navigate().to("https://www.ilovepdf.com/pdf_to_word");
		WebElement selectbutton=driver.findElement(By.xpath("//span[text()='Select PDF file']"));
		selectbutton.click();
		StringSelection stringselection=new StringSelection("D:\\Manual Testing\\Resume-Academic Counsellor.pdf");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(stringselection, null);//to copy inside clipboard
		Robot robot=new Robot();
		robot.delay(2000);
		robot.keyPress(KeyEvent.VK_CONTROL);//VK_CONTROL is the constant inside the class KeyEvent.VK-->Virtual Key
		robot.keyPress(KeyEvent.VK_V);//VK_V is the constant inside the class KeyEvent
		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyPress(KeyEvent.VK_ENTER);//VK_ENTER is the constant inside the class KeyEvent
		robot.keyRelease(KeyEvent.VK_ENTER);
		
	}
	
}
