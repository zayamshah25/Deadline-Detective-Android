package com.deadlinedetective.app;

/** Simple model object. All data in this assignment is dummy data. */
public class Assignment {
    public int id;
    public String title;
    public String subject;
    public String deadline;
    public int daysLeft;
    public int hours;
    public String priority;
    public boolean completed;

    public Assignment(int id, String title, String subject, String deadline,
                      int daysLeft, int hours, String priority, boolean completed) {
        this.id = id;
        this.title = title;
        this.subject = subject;
        this.deadline = deadline;
        this.daysLeft = daysLeft;
        this.hours = hours;
        this.priority = priority;
        this.completed = completed;
    }

    public boolean isOverdue() {
        return !completed && daysLeft < 0;
    }

    public int priorityColorRes() {
        switch (priority) {
            case "High":
                return R.color.dd_red;
            case "Medium":
                return R.color.dd_amber;
            default:
                return R.color.dd_green;
        }
    }
}
