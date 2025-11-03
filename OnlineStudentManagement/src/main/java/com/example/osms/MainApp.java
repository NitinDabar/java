package com.example.osms;

import java.util.List;
import java.util.Scanner;
import com.example.osms.config.AppConfig;
import com.example.osms.model.Course;
import com.example.osms.model.Payment;
import com.example.osms.model.Student;
import com.example.osms.service.FeeService;
import com.example.osms.service.StudentService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApp {
    public static void main(String[] args) {
        try (AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class)) {
            StudentService studentService = ctx.getBean(StudentService.class);
            FeeService feeService = ctx.getBean(FeeService.class);
            Scanner scanner = new Scanner(System.in);

            System.out.println("=== Online Student Management System ===");
            boolean running = true;
            while (running) {
                printMenu();
                String choice = scanner.nextLine();
                try {
                    switch (choice) {
                        case "1":
                            System.out.print("Course name: ");
                            String cn = scanner.nextLine();
                            System.out.print("Duration: ");
                            String dur = scanner.nextLine();
                            Course c = studentService.addCourse(cn, dur);
                            System.out.println("Added course with ID: " + c.getId());
                            break;
                        case "2":
                            System.out.print("Student name: ");
                            String sn = scanner.nextLine();
                            System.out.print("Course ID (or blank): ");
                            String cidStr = scanner.nextLine();
                            Long cid = cidStr.isBlank() ? null : Long.parseLong(cidStr);
                            Long sid = studentService.addStudent(sn, cid);
                            System.out.println("Added student with ID: " + sid);
                            break;
                        case "3":
                            System.out.print("Student ID: ");
                            Long usid = Long.parseLong(scanner.nextLine());
                            System.out.print("New name (or blank): ");
                            String newName = scanner.nextLine();
                            System.out.print("New Course ID (or blank): ");
                            String ncidStr = scanner.nextLine();
                            Long ncid = ncidStr.isBlank() ? null : Long.parseLong(ncidStr);
                            studentService.updateStudent(usid, newName.isBlank() ? null : newName, ncid);
                            System.out.println("Student updated.");
                            break;
                        case "4":
                            System.out.print("Student ID: ");
                            Long dsid = Long.parseLong(scanner.nextLine());
                            studentService.deleteStudent(dsid);
                            System.out.println("Student deleted.");
                            break;
                        case "5":
                            List<Student> students = studentService.getAllStudents();
                            students.forEach(System.out::println);
                            break;
                        case "6":
                            System.out.print("Student ID: ");
                            Long gsid = Long.parseLong(scanner.nextLine());
                            Student s = studentService.getStudent(gsid);
                            System.out.println(s);
                            break;
                        case "7":
                            System.out.print("Student ID: ");
                            Long psid = Long.parseLong(scanner.nextLine());
                            System.out.print("Amount: ");
                            double amt = Double.parseDouble(scanner.nextLine());
                            feeService.payFees(psid, amt);
                            System.out.println("Payment recorded.");
                            break;
                        case "8":
                            System.out.print("Student ID: ");
                            Long rsid = Long.parseLong(scanner.nextLine());
                            System.out.print("Amount: ");
                            double ramt = Double.parseDouble(scanner.nextLine());
                            feeService.refundFees(rsid, ramt);
                            System.out.println("Refund recorded.");
                            break;
                        case "9":
                            System.out.print("Student ID: ");
                            Long ps = Long.parseLong(scanner.nextLine());
                            List<Payment> payList = feeService.getPayments(ps);
                            payList.forEach(p -> System.out.println(p.getId() + " | " + p.getAmount() + " | " + p.getDate()));
                            break;
                        case "10":
                            studentService.getAllCourses().forEach(System.out::println);
                            break;
                        case "0":
                            running = false;
                            break;
                        default:
                            System.out.println("Invalid choice.");
                    }
                } catch (Exception e) {
                    System.out.println("Error: " + e.getMessage());
                }
            }
            System.out.println("Exiting...");
        }
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("1. Add Course");
        System.out.println("2. Add Student");
        System.out.println("3. Update Student");
        System.out.println("4. Delete Student");
        System.out.println("5. View All Students");
        System.out.println("6. View Student By ID");
        System.out.println("7. Pay Fees");
        System.out.println("8. Refund Fees");
        System.out.println("9. View Payments By Student");
        System.out.println("10. View All Courses");
        System.out.println("0. Exit");
        System.out.print("Choose: ");
    }
}


