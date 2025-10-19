package com.wAGRICASH_16658825;

public class Task {
    private String title;
    private String deadline;
    private String subject;
    private String priority;

    public Task(String title, String deadline, String subject, String priority) {
        this.title = title;
        this.deadline = deadline;
        this.subject = subject;
        this.priority = priority;
    }

    public String getTitle() {
        return title;
    }

    public String getDeadline() {
        return deadline;
    }

    public String getSubject() {
        return subject;
    }

    public String getPriority() {
        return priority;
    }
}
