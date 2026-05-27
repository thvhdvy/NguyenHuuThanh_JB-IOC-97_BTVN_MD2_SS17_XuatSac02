package xuatsac02_quanlysinhvien;
import xuatsac02_quanlysinhvien.entity.Course;
import xuatsac02_quanlysinhvien.entity.Student;
import xuatsac02_quanlysinhvien.manager.StudentManager;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentManager manager =
                new StudentManager();

        int choice;

        do {

            System.out.println("\n========== MENU ==========");
            System.out.println("1. Them sinh vien");
            System.out.println("2. Them khoa hoc");
            System.out.println("3. Ghi danh sinh vien");
            System.out.println("4. Hien thi sinh vien & diem");
            System.out.println("5. Cap nhat diem");
            System.out.println("0. Thoat");

            System.out.print("Nhap lua chon: ");

            try {

                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:

                        try {

                            System.out.println(
                                    "\n=== THEM SINH VIEN ==="
                            );

                            System.out.print("Nhap ten: ");
                            String name = sc.nextLine();

                            System.out.print("Nhap email: ");
                            String email = sc.nextLine();

                            if (name.isBlank()
                                    || email.isBlank()) {

                                throw new Exception(
                                        "Du lieu khong duoc rong!"
                                );
                            }

                            Student student =
                                    new Student(name, email);

                            boolean result =
                                    manager.addStudent(student);

                            if (result) {

                                System.out.println(
                                        "Them sinh vien thanh cong!"
                                );

                            } else {

                                System.out.println(
                                        "Them sinh vien that bai!"
                                );
                            }

                        } catch (Exception e) {

                            System.out.println(e.getMessage());
                        }

                        break;

                    case 2:

                        try {

                            System.out.println(
                                    "\n=== THEM KHOA HOC ==="
                            );

                            System.out.print("Nhap ten khoa hoc: ");
                            String title = sc.nextLine();

                            System.out.print("Nhap so tin chi: ");

                            int credits =
                                    Integer.parseInt(sc.nextLine());

                            Course course =
                                    new Course(title, credits);

                            boolean result =
                                    manager.addCourse(course);

                            if (result) {

                                System.out.println(
                                        "Them khoa hoc thanh cong!"
                                );

                            } else {

                                System.out.println(
                                        "Them khoa hoc that bai!"
                                );
                            }

                        } catch (Exception e) {

                            System.out.println(e.getMessage());
                        }

                        break;

                    case 3:

                        try {

                            System.out.println(
                                    "\n=== GHI DANH SINH VIEN ==="
                            );

                            System.out.print("Nhap ID sinh vien: ");

                            int studentId =
                                    Integer.parseInt(sc.nextLine());

                            System.out.print("Nhap ID khoa hoc: ");

                            int courseId =
                                    Integer.parseInt(sc.nextLine());

                            boolean result =
                                    manager.enrollStudent(
                                            studentId,
                                            courseId
                                    );

                            if (result) {

                                System.out.println(
                                        "Ghi danh thanh cong!"
                                );

                            } else {

                                System.out.println(
                                        "Ghi danh that bai!"
                                );
                            }

                        } catch (Exception e) {

                            System.out.println(e.getMessage());
                        }

                        break;

                    case 4:

                        System.out.println(
                                "\n=== DANH SACH SINH VIEN ==="
                        );

                        manager.listStudentsAndGrades();

                        break;

                    case 5:

                        try {

                            System.out.println(
                                    "\n=== CAP NHAT DIEM ==="
                            );

                            System.out.print("Nhap ID sinh vien: ");

                            int studentId =
                                    Integer.parseInt(sc.nextLine());

                            System.out.print("Nhap ID khoa hoc: ");

                            int courseId =
                                    Integer.parseInt(sc.nextLine());

                            System.out.print("Nhap diem: ");

                            double grade =
                                    Double.parseDouble(sc.nextLine());

                            boolean result =
                                    manager.updateStudentGrade(
                                            studentId,
                                            courseId,
                                            grade
                                    );

                            if (result) {

                                System.out.println(
                                        "Cap nhat diem thanh cong!"
                                );

                            } else {

                                System.out.println(
                                        "Cap nhat diem that bai!"
                                );
                            }

                        } catch (Exception e) {

                            System.out.println(e.getMessage());
                        }

                        break;

                    case 0:

                        System.out.println(
                                "Thoat chuong trinh..."
                        );

                        break;

                    default:

                        System.out.println(
                                "Lua chon khong hop le!"
                        );
                }

            } catch (NumberFormatException e) {

                System.out.println("Vui long nhap so!");
                choice = -1;
            }

        } while (choice != 0);

        sc.close();
    }
}