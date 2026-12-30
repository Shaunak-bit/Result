package resultManager;

import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        CsvReader csvReader = new CsvReader();
        StudentDAO studentDAO = new StudentDAO();
        ResultService resultService = new ResultService();

        // read from CSV and save to Supabase
        List<Student> students = csvReader.readFile();
        studentDAO.saveStudents(students);

        // each student's average and grade
        for (Student student : students) {
            System.out.println(student.getStudentId() + " " + student.getName()
                    + " | Average: " + String.format("%.2f", resultService.getAverage(student))
                    + " | Grade: " + resultService.getGrade(student));
        }

        // top scorer
        resultService.getTopScorer(students).ifPresent(top ->
                System.out.println("\nTop scorer: " + top.getName()));

        // grouping by grade
        Map<String, List<Student>> groups = resultService.groupByGrade(students);

        for (Map.Entry<String, List<Student>> entry : groups.entrySet()) {
            System.out.println("\nGrade " + entry.getKey() + ":");

            for (Student student : entry.getValue()) {
                System.out.println("  " + student.getName());
            }
        }
    }
}