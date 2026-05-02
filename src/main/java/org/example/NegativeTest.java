package org.example;

public class NegativeTest extends AbstractionTest {

    //Constructor
    public NegativeTest(String testName) {
        super(testName);
    }

    @Override
    public void runTest() {
        System.out.println("Running Negative Test: " + testName);

        TestCase tc = new TestCase("");
        tc.setStatus("FAIL");

        System.out.println("Result: " + tc.getStatus());
    }
}