package resultManager;

import javax.sound.sampled.Line;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;

public class CsvReader {
    public List<Student> readFile(){

        LinkedHashMap<String, Student> students = new LinkedHashMap<>();
        Path filePath = Path.of("students.csv");

        try(BufferedReader reader = Files.newBufferedReader(filePath)){
            reader.readLine();

            String line;
            while((line = reader.readLine())!=null ){
                String [] parts = line.split(",");
                String  studentId = parts[0];
                String name = parts[1];
                String subject = parts[2];
                int marks = Integer.parseInt(parts[3].trim());
                Student student = students.get(studentId);

                if (student == null) {
                    student = new Student(studentId, name);
                    students.put(studentId, student);
                }
                student.addMarks(subject, marks);

            }
            return new ArrayList<>(students.values());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
