package testscript;

import org.testng.annotations.Test;

public class Sample extends Base{
	@Test(priority=1)
	public void show() {
		System.out.println("Sample");
	}
	@Test(priority=2)
	public void show1() {
		System.out.println("Test show");
	}
	@Test(priority=3)
	public void show2() {
		System.out.println("Display");
	}
}
