package org.example;

public class TestCase {

    //Variable
    private String status;

    //Constructor
    public TestCase (String status) {
        this.status = status;
    }

    //Getter
    public String getStatus() {
        return status;
    }

    //Setter
    public void setStatus(String status) {
        if (status.equals("PASS") || status.equals("FAIL")) {
            this.status = status;
        } else {
            System.out.println("Status hanya boleh PASS atau FAIL");
        }
    }
}
