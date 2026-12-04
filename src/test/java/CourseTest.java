import org.example.Address;
import org.example.Course;
import org.example.Department;
import org.example.Student;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CourseTest {
    @Test
    void courseConstructor_setsFields() {
        Department department = new Department("Math");
        Course course = new Course("programming 1", 3, department);

        Assertions.assertEquals("Programming 1", course.getCourseName());
        Assertions.assertEquals(3, course.getCredits());
        Assertions.assertTrue(course.getCourseId().startsWith("C-" + department.getDepartmentId() + "-"));
        Assertions.assertEquals(8, course.getCourseId().length());
        Assertions.assertTrue(course.getAssignments().isEmpty());
        Assertions.assertTrue(course.getRegisteredStudents().isEmpty());
    }

    @Test
    void courseConstructor_idIncreases() {
        Department department = new Department("Math");
        Course first = new Course("Programming 1", 3, department);
        Course second = new Course("Programming 2", 3, department);

        int firstNumber = Integer.parseInt(first.getCourseId().substring(first.getCourseId().length() - 2));
        int secondNumber = Integer.parseInt(second.getCourseId().substring(second.getCourseId().length() - 2));

        Assertions.assertEquals(firstNumber + 1, secondNumber);
    }

    @Test
    void isAssignmentWeightValid_sumIs100() {
        Department department = new Department("Math");
        Course course = new Course("Programming 1", 3, department);
        course.addAssignment("Exam01", 40);
        course.addAssignment("Exam02", 60);

        Assertions.assertTrue(course.isAssignmentWeightValid());
    }

    @Test
    void isAssignmentWeightValid_sumIsNot100() {
        Department department = new Department("Math");
        Course course = new Course("Programming 1", 3, department);
        course.addAssignment("Exam01", 40);
        course.addAssignment("Exam02", 50);

        Assertions.assertFalse(course.isAssignmentWeightValid());
    }

    @Test
    void addAssignment_addsAssignmentAndReturnsTrue() {
        Department department = new Department("Math");
        Course course = new Course("Programming 1", 3, department);

        Assertions.assertTrue(course.addAssignment("Exam01", 100));

        Assertions.assertEquals(1, course.getAssignments().size());
        Assertions.assertEquals("Exam01", course.getAssignments().get(0).getAssignmentName());
    }

    @Test
    void addAssignment_givesRegisteredStudentANullScore() {
        Address address = new Address(12, "Main St", "Montreal", Address.Province.QC, "A1B2C3");
        Department department = new Department("Math");
        Student student = new Student("ethan collins", Student.Gender.MALE, address, department);
        Course course = new Course("Programming 1", 3, department);
        course.registerStudent(student);

        course.addAssignment("Exam01", 100);

        Assertions.assertEquals(1, course.getAssignments().get(0).getScores().size());
        Assertions.assertNull(course.getAssignments().get(0).getScores().get(0));
    }

    @Test
    void registerStudent_addsStudentAndNullScores() {
        Address address = new Address(12, "Main St", "Montreal", Address.Province.QC, "A1B2C3");
        Department department = new Department("Math");
        Student student = new Student("ethan collins", Student.Gender.MALE, address, department);
        Course course = new Course("Programming 1", 3, department);
        course.addAssignment("Exam01", 100);

        Assertions.assertTrue(course.registerStudent(student));

        Assertions.assertTrue(course.getRegisteredStudents().contains(student));
        Assertions.assertEquals(1, course.getAssignments().get(0).getScores().size());
        Assertions.assertNull(course.getAssignments().get(0).getScores().get(0));
        Assertions.assertEquals(1, course.getFinalScores().size());
        Assertions.assertNull(course.getFinalScores().get(0));
    }

    @Test
    void registerStudent_alreadyRegistered() {
        Address address = new Address(12, "Main St", "Montreal", Address.Province.QC, "A1B2C3");
        Department department = new Department("Math");
        Student student = new Student("ethan collins", Student.Gender.MALE, address, department);
        Course course = new Course("Programming 1", 3, department);
        course.registerStudent(student);

        Assertions.assertFalse(course.registerStudent(student));
        Assertions.assertEquals(1, course.getRegisteredStudents().size());
    }

    @Test
    void calcStudentsAverage_weightedAverage() {
        Address address = new Address(12, "Main St", "Montreal", Address.Province.QC, "A1B2C3");
        Department department = new Department("Math");
        Student student = new Student("ethan collins", Student.Gender.MALE, address, department);
        Course course = new Course("Programming 1", 3, department);
        course.addAssignment("Exam01", 40);
        course.addAssignment("Exam02", 60);
        course.registerStudent(student);
        course.getAssignments().get(0).getScores().set(0, 80);
        course.getAssignments().get(1).getScores().set(0, 90);

        // 80 * 0.4 + 90 * 0.6 = 86
        Assertions.assertArrayEquals(new int[]{86}, course.calcStudentsAverage());
    }

    @Test
    void generateScores_fillsScoresAndFinalScores() {
        Address address = new Address(12, "Main St", "Montreal", Address.Province.QC, "A1B2C3");
        Department department = new Department("Math");
        Student student = new Student("ethan collins", Student.Gender.MALE, address, department);
        Course course = new Course("Programming 1", 3, department);
        course.addAssignment("Exam01", 100);
        course.registerStudent(student);

        course.generateScores();

        Integer score = course.getAssignments().get(0).getScores().get(0);
        Integer finalScore = course.getFinalScores().get(0);
        Assertions.assertNotNull(score);
        Assertions.assertNotNull(finalScore);
        Assertions.assertTrue(finalScore >= 0 && finalScore <= 100);
    }

    @Test
    void courseToSimplifiedString_idNameCreditsDepartment() {
        Department department = new Department("Math");
        Course course = new Course("programming 1", 3, department);

        Assertions.assertEquals(course.getCourseId() + " Programming 1 3.0 Math", course.toSimplifiedString());
    }

    @Test
    void courseToString_containsDetailsAndWeightLine() {
        Address address = new Address(12, "Main St", "Montreal", Address.Province.QC, "A1B2C3");
        Department department = new Department("Math");
        Student student = new Student("ethan collins", Student.Gender.MALE, address, department);
        Course course = new Course("Programming 1", 3, department);
        course.addAssignment("Exam01", 100);
        course.registerStudent(student);

        String text = course.toString();

        Assertions.assertTrue(text.contains(course.getCourseId()));
        Assertions.assertTrue(text.contains("Programming 1"));
        Assertions.assertTrue(text.contains("Exam01"));
        Assertions.assertTrue(text.contains(student.getStudentId()));
        Assertions.assertTrue(text.contains("Assignment weights valid: true"));
    }
}
