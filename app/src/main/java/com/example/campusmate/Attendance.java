
package com.example.campusmate;

public class Attendance {

    private int id;
    private String subject;
    private int totalClasses;
    private int presentClasses;
    private int absentClasses;

    public Attendance(int id, String subject,
                      int totalClasses, int presentClasses,
                      int absentClasses) {

        this.id = id;
        this.subject = subject;
        this.totalClasses = totalClasses;
        this.presentClasses = presentClasses;
        this.absentClasses = absentClasses;
    }

    public int getId() {
        return id;
    }

    public String getSubject() {
        return subject;
    }

    public int getTotalClasses() {
        return totalClasses;
    }

    public int getPresentClasses() {
        return presentClasses;
    }

    public int getAbsentClasses() {
        return absentClasses;
    }

    public double getPercentage() {

        if (totalClasses == 0) {
            return 0;
        }

        return (presentClasses * 100.0) / totalClasses;
    }
}
