package com.example.bestbrofinderlogin;

public class userDataNotificationPage {

    String age;
    String phoneNumber;
    String firstName;

    public userDataNotificationPage(String age, String phoneNumber, String firstName) {
        this.age = age;
        this.phoneNumber = phoneNumber;
        this.firstName = firstName;
    }

    public String getAge() {
        return age;
    }

    public void setAge(String age) {
        this.age = age;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
}
