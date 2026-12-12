package RetryAnalyzerTest;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

/**
 * Re-runs a failed test up to MAX_RETRY times.
 * Use it with: @Test(retryAnalyzer = RetryAnalyzer.class)
 */
public class RetryAnalyzer implements IRetryAnalyzer {

    private int count = 0;
    private static final int MAX_RETRY = 2;

    @Override
    public boolean retry(ITestResult result) {
        if (count < MAX_RETRY) {
            count++;
            System.out.println("[Retry] " + result.getName() + " -> retry #" + count);
            return true;   // run again
        }
        return false;      // give up, report failure
    }
}
