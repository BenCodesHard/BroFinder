package com.example.bestbrofinderlogin;

public class UserInformation {
    private String firstName;
    private String lastName;
    private String location;
    private String schedule;
    private String gender;
    private String bio;
    private int age;
    public UserInformation(){

    }





    public UserInformation(String firstName, String lastName, String location, String schedule, String gender, String bio, int age) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.location = location;
        this.schedule = schedule;
        this.gender = gender;
        this.age = age;
        this.bio = bio;
    }
    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getSchedule() {
        return schedule;
    }

    public void setSchedule(String schedule) {
        this.schedule = schedule;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    @Override
    public String toString() {
        return "UserInformation{" +
                "firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", location='" + location + '\'' +
                ", schedule='" + schedule + '\'' +
                ", gender='" + gender + '\'' +
                ", bio='" + bio + '\'' +
                ", age=" + age +
                '}';
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
