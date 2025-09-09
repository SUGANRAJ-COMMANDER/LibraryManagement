package com;

public class User {

    private String username, password;
    private int rollno, year;

    // Constructor for login (username and password only)
    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    // Constructor for session user details (including rollno and year)
    public User(String username, String password, int rollno, int year) {
        this.username = username;
        this.password = password;
        this.rollno = rollno;
        this.year = year;
    }

    @Override
    public String toString() {
        return "User [username=" + username + ", password=" + password + ", rollno=" + rollno + ", year=" + year + "]";
    }

    // Getters and Setters
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public int getRollno() {
        return rollno;
    }

    public void setRollno(int rollno) {
        this.rollno = rollno;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }
}
