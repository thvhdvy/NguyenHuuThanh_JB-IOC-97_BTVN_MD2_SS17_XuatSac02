package xuatsac02_quanlysinhvien.manager;

import xuatsac02_quanlysinhvien.entity.Course;
import xuatsac02_quanlysinhvien.entity.Student;
import config.ConnectionDB;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class StudentManager {

    // THEM SINH VIEN
    public boolean addStudent(Student student) {

        String checkSql =
                "SELECT * FROM students WHERE email = ?";

        String insertSql =
                """
                INSERT INTO students(name, email)
                VALUES (?, ?)
                """;

        try (Connection conn = ConnectionDB.openConnection()) {

            PreparedStatement checkStmt =
                    conn.prepareStatement(checkSql);

            checkStmt.setString(1, student.getEmail());

            ResultSet rs = checkStmt.executeQuery();

            if (rs.next()) {

                System.out.println("Email da ton tai!");
                return false;
            }

            PreparedStatement insertStmt =
                    conn.prepareStatement(insertSql);

            insertStmt.setString(1, student.getName());
            insertStmt.setString(2, student.getEmail());

            int rows = insertStmt.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    // THEM KHOA HOC
    public boolean addCourse(Course course) {

        String checkSql =
                "SELECT * FROM courses WHERE title = ?";

        String insertSql =
                """
                INSERT INTO courses(title, credits)
                VALUES (?, ?)
                """;

        try (Connection conn = ConnectionDB.openConnection()) {

            PreparedStatement checkStmt =
                    conn.prepareStatement(checkSql);

            checkStmt.setString(1, course.getTitle());

            ResultSet rs = checkStmt.executeQuery();

            if (rs.next()) {

                System.out.println("Khoa hoc da ton tai!");
                return false;
            }

            PreparedStatement insertStmt =
                    conn.prepareStatement(insertSql);

            insertStmt.setString(1, course.getTitle());
            insertStmt.setInt(2, course.getCredits());

            int rows = insertStmt.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    // GHI DANH
    public boolean enrollStudent(
            int studentId,
            int courseId
    ) {

        String checkStudent =
                "SELECT * FROM students WHERE id = ?";

        String checkCourse =
                "SELECT * FROM courses WHERE id = ?";

        String insertSql =
                """
                INSERT INTO enrollments(student_id,
                                        course_id)
                VALUES (?, ?)
                """;

        try (Connection conn = ConnectionDB.openConnection()) {

            PreparedStatement stuStmt =
                    conn.prepareStatement(checkStudent);

            stuStmt.setInt(1, studentId);

            ResultSet stuRs = stuStmt.executeQuery();

            if (!stuRs.next()) {

                System.out.println("Sinh vien khong ton tai!");
                return false;
            }

            PreparedStatement couStmt =
                    conn.prepareStatement(checkCourse);

            couStmt.setInt(1, courseId);

            ResultSet couRs = couStmt.executeQuery();

            if (!couRs.next()) {

                System.out.println("Khoa hoc khong ton tai!");
                return false;
            }

            PreparedStatement insertStmt =
                    conn.prepareStatement(insertSql);

            insertStmt.setInt(1, studentId);
            insertStmt.setInt(2, courseId);

            int rows = insertStmt.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    // HIEN THI SINH VIEN & DIEM
    public void listStudentsAndGrades() {

        String sql =
                """
                SELECT s.id,
                       s.name,
                       c.title,
                       e.grade
                       
                FROM enrollments e
                
                JOIN students s
                ON e.student_id = s.id
                
                JOIN courses c
                ON e.course_id = c.id
                
                ORDER BY s.id
                """;

        try (Connection conn = ConnectionDB.openConnection()) {

            PreparedStatement stmt =
                    conn.prepareStatement(sql);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                System.out.println(
                        rs.getInt("id")
                                + " | "
                                + rs.getString("name")
                                + " | "
                                + rs.getString("title")
                                + " | "
                                + rs.getBigDecimal("grade")
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // CAP NHAT DIEM
    public boolean updateStudentGrade(
            int studentId,
            int courseId,
            double grade
    ) {

        String checkSql =
                """
                SELECT *
                FROM enrollments
                WHERE student_id = ?
                AND course_id = ?
                """;

        String updateSql =
                """
                UPDATE enrollments
                SET grade = ?
                WHERE student_id = ?
                AND course_id = ?
                """;

        try (Connection conn = ConnectionDB.openConnection()) {

            PreparedStatement checkStmt =
                    conn.prepareStatement(checkSql);

            checkStmt.setInt(1, studentId);
            checkStmt.setInt(2, courseId);

            ResultSet rs = checkStmt.executeQuery();

            if (!rs.next()) {

                System.out.println("Khong tim thay ghi danh!");
                return false;
            }

            PreparedStatement updateStmt =
                    conn.prepareStatement(updateSql);

            updateStmt.setDouble(1, grade);
            updateStmt.setInt(2, studentId);
            updateStmt.setInt(3, courseId);

            int rows = updateStmt.executeUpdate();

            return rows > 0;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }
}
