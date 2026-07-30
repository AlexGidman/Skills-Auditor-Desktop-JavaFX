import org.junit.platform.launcher.Launcher;
import org.junit.platform.launcher.LauncherDiscoveryRequest;
import org.junit.platform.launcher.core.LauncherDiscoveryRequestBuilder;
import org.junit.platform.launcher.core.LauncherFactory;
import org.junit.platform.launcher.listeners.SummaryGeneratingListener;
import org.junit.platform.launcher.listeners.TestExecutionSummary;

import static org.junit.platform.engine.discovery.DiscoverySelectors.selectClass;

public class TestRunner {
    public static void main(String[] args) {
        LauncherDiscoveryRequest request = LauncherDiscoveryRequestBuilder.request()
                .selectors(selectClass(TestSuite.class))
                .build();
        SummaryGeneratingListener listener = new SummaryGeneratingListener();
        Launcher launcher = LauncherFactory.create();
        launcher.registerTestExecutionListeners(listener);
        launcher.execute(request);

        TestExecutionSummary summary = listener.getSummary();
        long totalTests = summary.getTestsFoundCount();
        long failedTests = summary.getTestsFailedCount();
        long passedTests = summary.getTestsSucceededCount();

        summary.getFailures().forEach(failure -> System.out.println(failure.getException()));

        StringBuilder sb = new StringBuilder();
        if (failedTests > 0) {
            sb.append("\u001B[31m"); //ANSI RED
        } else {
            sb.append("\u001B[32m"); //ANSI GREEN
        }
        sb.append(String.format("%d TESTS RAN: %d PASSED, %d FAILED",
                totalTests, passedTests, failedTests));
        sb.append("\u001B[0m"); //ANSI RESET

        System.out.println(sb);
    }
}
