package org.example;

public class PositiveTest extends AbstractionTest{

    //Constructor
    public PositiveTest(String testName) {
        super(testName);
    }

    @Override
    public void runTest() {
        System.out.println("Running Postive Test Case : " + testName);

        TestCase tc = new TestCase("");
        tc.setStatus("PASS");

        System.out.println("Result: " +tc.getStatus());
    }
}
