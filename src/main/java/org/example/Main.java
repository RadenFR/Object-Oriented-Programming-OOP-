package org.example;

public class Main {

    public static void main(String[] args) {

        // Polymorphism (pakai parent class)
        AbstractionTest test1 = new PositiveTest("Login Valid");
        AbstractionTest test2 = new NegativeTest("Login Invalid");

        // Jalankan test
        test1.runTest();
        test2.runTest();
    }
}