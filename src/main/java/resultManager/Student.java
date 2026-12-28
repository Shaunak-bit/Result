package resultManager;

import java.util.HashMap;
import java.util.Map;

public class Student {
    private String studentId;
    private String name;
    private Map<String, Integer> marks;

    public Student(String studentId, String name) {
        this.studentId = studentId;
        this.name = name;
        this.marks = new HashMap<>();
    }

    public String getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public Map<String, Integer> getMarks() {
        return marks;
    }

    public void addMarks(String subject, int score) {
        if (subject == null || subject.isBlank() || score < 0 || score > 100) {
            throw new IllegalArgumentException("Invalid marks: subject=" + subject + ", score=" + score);
        }
        if (marks.containsKey(subject)) {
            System.out.println("Warning: " + name + " already has marks for " + subject + ", keeping the old score.");
            return;
        }
        marks.put(subject, score);
    }
}