package utilities;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyser implements IRetryAnalyzer {

	private int count = 0;

	private final int maxcount = 2;

	@Override
	public boolean retry(ITestResult result) {

		if (count < maxcount) {

			count++;

			return true;
		}

		return false;
	}

}
