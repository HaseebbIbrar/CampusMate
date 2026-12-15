
package com.example.campusmate;

public class Task {

    private int id;
    private String title;
    private String subject;
    private String description;
    private String dueDate;
    private String priority;
    private String status;

    public Task(int id, String title, String subject,
                String description, String dueDate,
                String priority, String status) {

        this.id = id;
        this.title = title;
        this.subject = subject;
        this.description = description;
        this.dueDate = dueDate;
        this.priority = priority;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getSubject() {
        return subject;
    }

    public String getDescription() {
        return description;
    }

    public String getDueDate() {
        return dueDate;
    }

    public String getPriority() {
        return priority;
    }

    public String getStatus() {
        return status;
    }
}
