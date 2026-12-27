import java.util.Scanner;
import java.util.ArrayList;
import java.time.Duration;
import java.time.LocalDateTime;

public class LoginAnalyzerTest {
    public static void main(String[] args) {
        LoginAnalyzerTest test = new LoginAnalyzerTest();

        boolean shouldWarnPass = test.testShouldWarn();
        System.out.println("Warning rule test passed: " + shouldWarnPass);

        boolean countFailurePass = test.testCountFailures();
        System.out.println("Counting test passed: " + countFailurePass);

        boolean fiveMinuteTest = test.fiveMinsTest();
        System.out.println("Five minute test passed: " + fiveMinuteTest);

        boolean fiveMinBoundry = test.testFiveMinsBoundry();
        System.out.println("Five mins boundry test passed: " + fiveMinBoundry);

        boolean passed = countFailurePass && shouldWarnPass && fiveMinuteTest && fiveMinBoundry;

        if (!passed) {
            System.exit(1);
        }
    }

    public boolean testShouldWarn(){
        LoginAnalyzer analyzer = new LoginAnalyzer();

        System.out.println("Test for 2 failures passed: " + (analyzer.shouldWarn(2) == false));
        System.out.println("Test for 3 failures passed: " + (analyzer.shouldWarn(3) == true));
        System.out.println("Test for 4 failures passed: " + (analyzer.shouldWarn(4) == true));


        return (analyzer.shouldWarn(2) == false && analyzer.shouldWarn(3) == true
                && analyzer.shouldWarn(4) == true);

    }

    public boolean testCountFailures(){
        LoginAnalyzer analyzer = new LoginAnalyzer();

        try (Scanner scanner = new Scanner("alex FAILED\nalex SUCCESS\nprat FAILED\nprat SUCCESS\nprat FAILED")) {
            var counts = analyzer.countFailures(scanner);
            int alexFailures = counts.getOrDefault("alex", 0);
            int pratFailures = counts.getOrDefault("prat", 0);
            return (alexFailures == 1 && pratFailures == 2);
        }
    }

    public boolean fiveMinsTest(){
        LoginAnalyzer analyzer = new LoginAnalyzer();
        ArrayList<LocalDateTime> times = new ArrayList<>();
        times.add(LocalDateTime.parse("2026-12-26T09:00:00")); times.add(LocalDateTime.parse("2026-12-26T09:04:00"));

        boolean warningAt904 = analyzer.shouldWarnWithinFiveMins(times);
        times.add(LocalDateTime.parse("2026-12-26T09:07:00"));

        boolean warningAt907 = analyzer.shouldWarnWithinFiveMins(times);

        times.add(LocalDateTime.parse("2026-12-26T09:08:00"));
        boolean warningAt908 = analyzer.shouldWarnWithinFiveMins(times);

        return (warningAt904==false) && (warningAt907==false) && (warningAt908==true);
    }

    public boolean testFiveMinsBoundry(){
        LoginAnalyzer analyzer = new LoginAnalyzer();
        ArrayList<LocalDateTime> times = new ArrayList<>();
        times.add(LocalDateTime.parse("2026-12-26T09:00:00"));
        times.add(LocalDateTime.parse("2026-12-26T09:03:00"));
        times.add(LocalDateTime.parse("2026-12-26T09:05:00"));
        boolean warningAtFiveMinutes = analyzer.shouldWarnWithinFiveMins(times);

        times.set(2, LocalDateTime.parse("2026-12-26T09:05:01"));
        boolean warningAfterFiveMinutes = analyzer.shouldWarnWithinFiveMins(times);

        return (warningAtFiveMinutes && !warningAfterFiveMinutes);
    }
}
