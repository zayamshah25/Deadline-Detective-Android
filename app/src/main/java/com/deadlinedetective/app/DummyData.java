package com.deadlinedetective.app;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Hard-coded assignments used by every screen (no database in Assignment 2). */
public class DummyData {

    public static final List<Assignment> ASSIGNMENTS = new ArrayList<>();

    static {
        ASSIGNMENTS.add(new Assignment(1, "ER Diagram for Library DB", "Database Systems", "08 Dec 2026", 4, 3, "High", false));
        ASSIGNMENTS.add(new Assignment(2, "Process Scheduling Report", "Operating Systems", "12 Dec 2026", 8, 5, "Medium", false));
        ASSIGNMENTS.add(new Assignment(3, "Assignment 2: UI and Navigation", "Mobile App Development", "10 Dec 2026", 6, 8, "High", false));
        ASSIGNMENTS.add(new Assignment(4, "UML Class Diagram Lab", "Software Design and Architecture", "06 Dec 2026", 2, 2, "High", false));
        ASSIGNMENTS.add(new Assignment(5, "SQL Joins Practice Sheet", "Database Systems", "01 Dec 2026", -3, 2, "Low", true));
        ASSIGNMENTS.add(new Assignment(6, "Memory Management Quiz Prep", "Operating Systems", "03 Dec 2026", -1, 2, "Medium", false));
    }

    public static Assignment byId(int id) {
        for (Assignment a : ASSIGNMENTS) {
            if (a.id == id) return a;
        }
        return null;
    }

    public static int nextId() {
        int max = 0;
        for (Assignment a : ASSIGNMENTS) max = Math.max(max, a.id);
        return max + 1;
    }

    public static int countCompleted() {
        int n = 0;
        for (Assignment a : ASSIGNMENTS) if (a.completed) n++;
        return n;
    }

    public static int countPending() {
        return ASSIGNMENTS.size() - countCompleted();
    }

    public static int countOverdue() {
        int n = 0;
        for (Assignment a : ASSIGNMENTS) if (a.isOverdue()) n++;
        return n;
    }

    /** Pending assignments, most urgent (fewest days left) first. */
    public static List<Assignment> pendingByUrgency() {
        List<Assignment> list = new ArrayList<>();
        for (Assignment a : ASSIGNMENTS) if (!a.completed) list.add(a);
        Collections.sort(list, (x, y) -> Integer.compare(x.daysLeft, y.daysLeft));
        return list;
    }
}
