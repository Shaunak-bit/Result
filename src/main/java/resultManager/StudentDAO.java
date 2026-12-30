package resultManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class StudentDAO {

    public void saveStudents(List<Student> students) {
        String stuSQL = "insert into students (student_id, name) values (?, ?) on conflict do nothing";
        String maSQL = "insert into marks (student_id, subject, score) values (?, ?, ?) on conflict do nothing";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stupsmt = conn.prepareStatement(stuSQL);
             PreparedStatement marpamt = conn.prepareStatement(maSQL)) {

            for (Student student : students) {
                stupsmt.setString(1, student.getStudentId());
                stupsmt.setString(2, student.getName());
                stupsmt.executeUpdate();

                for (Map.Entry<String, Integer> entry : student.getMarks().entrySet()) {
                    marpamt.setString(1, student.getStudentId());
                    marpamt.setString(2, entry.getKey());
                    marpamt.setInt(3, entry.getValue());
                    marpamt.executeUpdate();
                }
            }

            System.out.println("Students saved");

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Student> loadStudents() {
        String sql = "select s.student_id, s.name, m.subject, m.score "
                + "from students s "
                + "left join marks m on s.student_id = m.student_id "
                + "order by s.student_id";

        Map<String, Student> students = new LinkedHashMap<>();

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement statement = conn.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                String studentId = resultSet.getString("student_id");
                String name = resultSet.getString("name");
                String subject = resultSet.getString("subject");
                int score = resultSet.getInt("score");

                Student student = students.computeIfAbsent(studentId, id -> new Student(id, name));

                if (subject != null) {
                    student.addMarks(subject, score);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return new ArrayList<>(students.values());
    }
}