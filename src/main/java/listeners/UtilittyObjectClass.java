package listeners;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;

public class UtilittyObjectClass {

	public static ThreadLocal<ExtentTest> test = new ThreadLocal<ExtentTest>();

	public static ExtentTest getTest() {
		return test.get();
	}

	public static void setTest(ExtentTest acttest) {
		test.set(acttest);
	}
	
	

}

