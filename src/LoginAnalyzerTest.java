public class LoginAnalyzerTest {
    public static void main(String[] args) {
        LoginAnalyzerTest test = new LoginAnalyzerTest();

        boolean passed = test.testShouldWarn();
        System.out.println("Warning rule test passed: " + passed);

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
}
