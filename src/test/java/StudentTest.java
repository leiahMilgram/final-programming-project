import org.example.Address;
import org.example.Course;
import org.example.Department;
import org.example.Student;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

public class StudentTest {

    @Test
    void studentConstructor_setsFields() {
        Address address = new Address(12, "Main St", "Montreal", Address.Province.QC, "A1B2C3");
        Department department = new Department("Math");
        Student student = new Student("ethan collins", Student.Gender.MALE, address, department);

        Assertions.assertEquals("Ethan Collins", student.getStudentName());
        Assertions.assertEquals(Student.Gender.MALE, student.getGender());
        Assertions.assertEquals("Math", student.getDepartment().getDepartmentName());
        Assertions.assertTrue(student.getStudentId().startsWith("S"));
        Assertions.assertEquals(7, student.getStudentId().length());
        Assertions.assertTrue(student.getRegisteredCourses().isEmpty());
    }

    @Test
    void studentConstructor_idIncreases() {
        Address address = new Address(12, "Main St", "Montreal", Address.Province.QC, "A1B2C3");
        Department department = new Department("Math");
        Student first = new Student("ethan collins", Student.Gender.MALE, address, department);
        Student second = new Student("ava harrington", Student.Gender.FEMALE, address, department);

        int firstNumber = Integer.parseInt(first.getStudentId().substring(1));
        int secondNumber = Integer.parseInt(second.getStudentId().substring(1));

        Assertions.assertEquals(firstNumber + 1, secondNumber);
    }

    @Test
    void registerCourse_addsBothSidesAndNullScore() {
        Address address = new Address(12, "Main St", "Montreal", Address.Province.QC, "A1B2C3");
        Department department = new Department("Math");
        Student student = new Student("ethan collins", Student.Gender.MALE, address, department);
        Course course = new Course("Programming 1", 3, department);
        course.addAssignment("Exam01", 100);

        Assertions.assertTrue(student.registerCourse(course));

        Assertions.assertTrue(student.getRegisteredCourses().contains(course));
        Assertions.assertTrue(course.getRegisteredStudents().contains(student));
        Assertions.assertEquals(1, course.getAssignments().get(0).getScores().size());
        Assertions.assertNull(course.getAssignments().get(0).getScores().get(0));
    }

    @Test
    void registerCourse_alreadyRegistered() {
        Address address = new Address(12, "Main St", "Montreal", Address.Province.QC, "A1B2C3");
        Department department = new Department("Math");
        Student student = new Student("ethan collins", Student.Gender.MALE, address, department);
        Course course = new Course("Programming 1", 3, department);
        student.registerCourse(course);

        Assertions.assertFalse(student.registerCourse(course));
        Assertions.assertEquals(1, student.getRegisteredCourses().size());
    }

    @Test
    void dropCourse_removesBothSides() {
        Address address = new Address(12, "Main St", "Montreal", Address.Province.QC, "A1B2C3");
        Department department = new Department("Math");
        Student student = new Student("ethan collins", Student.Gender.MALE, address, department);
        Course course = new Course("Programming 1", 3, department);
        student.registerCourse(course);

        Assertions.assertTrue(student.dropCourse(course));

        Assertions.assertTrue(student.getRegisteredCourses().isEmpty());
        Assertions.assertTrue(course.getRegisteredStudents().isEmpty());
    }

    @Test
    void dropCourse_notRegistered() {
        Address address = new Address(12, "Main St", "Montreal", Address.Province.QC, "A1B2C3");
        Department department = new Department("Math");
        Student student = new Student("ethan collins", Student.Gender.MALE, address, department);
        Course course = new Course("Programming 1", 3, department);

        Assertions.assertFalse(student.dropCourse(course));
    }
}


