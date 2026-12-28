package resultManager;

import java.util.Optional;
import java.util.*;

public class ResultService {
    public double getAverage(Student student){
        if (student.getMarks().isEmpty()) {
            return 0;
        }

        int total = 0;

        for(int score:student.getMarks().values()){
            total+=score;
        }
        return (double) total / student.getMarks().size();
    }
    public Optional<Student> getTopScorer(List<Student> students) {
        Student topStudent = null;
        double highest = 0;

        for (Student student : students) {
            double average = getAverage(student);

            if (topStudent == null || average > highest) {
                topStudent = student;
                highest = average;
            }
        }

        return Optional.ofNullable(topStudent);
    }
    public String getGrade(Student student){
        double avg = getAverage(student);

        if(avg>=80){
            return "A";
        } else if (avg >= 60) {
            return "B";
        }
        return "C";
    }
    public Map<String, List<Student>> groupByGrade(List<Student> students){
        HashMap<String,List<Student>> map = new HashMap<>();
        ArrayList<Student> list = new ArrayList<>();

        for(Student student:students){
            String grade = getGrade(student);

            if (!map.containsKey(grade)) {
                map.put(grade, new ArrayList<>());
            }
            map.get(grade).add(student);

        }
        return map;
    }
}
