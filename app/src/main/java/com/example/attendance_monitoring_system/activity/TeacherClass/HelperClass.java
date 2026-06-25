package com.example.attendance_monitoring_system.activity.TeacherClass;

public class HelperClass {
    String name, email, username, pass, course;


    public HelperClass(String name, String email, String username, String pass, String course) {
        this.name = name;
        this.email = email;
        this.username = username;
        this.pass = pass;
        this.course = course;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPass() {
        return pass;
    }

    public void setPass(String pass) {
        this.pass = pass;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public HelperClass() {
    }
}
