package demo.api;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

/**
 * RetryAnalyzer retries failed tests up to a configurable limit.
 * Attach to @Test with retryAnalyzer = RetryAnalyzer.class
 */
public class RetryAnalyzer implements IRetryAnalyzer {
    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(RetryAnalyzer.class);
    private int retryCount = 0;
    private static final int maxRetryCount = 2; // Retry up to 2 times

    @Override
    public boolean retry(ITestResult result) {
        if (retryCount < maxRetryCount) {
            retryCount++;
            log.warn("[RetryAnalyzer] Retrying test {} (attempt {}/{})", result.getName(), retryCount, maxRetryCount);
            return true;
        }
        return false;
    }
}
