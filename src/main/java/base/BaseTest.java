package base;

import java.nio.file.Paths;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.microsoft.playwright.Page;


public class BaseTest {

	protected static Page page;

	@BeforeMethod

	public void setUp() {

		page = PlaywrightFactory.initBrowser();
	}

	@AfterMethod

	public void tearDown(ITestResult result) {

		String timeStamp = String.valueOf(System.currentTimeMillis());

		if (ITestResult.FAILURE == result.getStatus()) {

			String testName = result.getName();

			PlaywrightFactory.getPage()
					.screenshot(new Page.ScreenshotOptions().setPath(Paths
							.get(System.getProperty("user.dir") + "screenshots/" + testName + "_" + timeStamp + ".png"))
							.setFullPage(true));
		}
		PlaywrightFactory.closeBrowser();

	}

}
