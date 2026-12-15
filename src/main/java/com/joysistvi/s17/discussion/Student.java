package com.joysistvi.s17.discussion;

public class Student {
    private int studID;
    private String name;
    private String course;
    private int yearLevel;

    public Student(int studID, String name, String course, int yearLevel) {
        this.studID = studID;
        this.name = name;
        this.course = course;
        this.yearLevel = yearLevel;
    }

    public int getStudID() {
        return studID;
    }

    public void setStudID(int studID) {
        this.studID = studID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public int getYearLevel() {
        return yearLevel;
    }

    public void setYearLevel(int yearLevel) {
        this.yearLevel = yearLevel;
    }

    @Override
    public String toString() {
        return "Student{" +
                "studID=" + studID +
                ", name='" + name + '\'' +
                ", course='" + course + '\'' +
                ", yearLevel=" + yearLevel +
                '}';
    }
}
