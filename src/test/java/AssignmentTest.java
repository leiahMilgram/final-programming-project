import org.example.Assignment;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class AssignmentTest {

    @Test
    void assignmentConstructor_setsFields() {
        Assignment assignment = new Assignment("Exam01", 30);

        Assertions.assertEquals("Exam01", assignment.getAssignmentName());
        Assertions.assertEquals(30, assignment.getWeight());
        Assertions.assertTrue(assignment.getScores().isEmpty());
    }

    @Test
    void assignmentConstructor_idIncreases() {
        Assignment first = new Assignment("Exam01", 30);
        Assignment second = new Assignment("Exam02", 30);

        int firstNumber = Integer.parseInt(first.getAssignmentId());
        int secondNumber = Integer.parseInt(second.getAssignmentId());

        Assertions.assertEquals(firstNumber + 1, secondNumber);
    }

    @Test
    void calcAssignmentAvg_normalScores() {
        Assignment assignment = new Assignment("Exam01", 30);
        assignment.getScores().add(80);
        assignment.getScores().add(90);

        Assertions.assertEquals(85.0, assignment.calcAssignmentAvg(), 0.001);
    }

    @Test
    void generateRandomScore_scoresInRange() {
        Assignment assignment = new Assignment("Exam01", 30);
        for (int i = 0; i < 50; i++) {
            assignment.getScores().add(null);
        }

        assignment.generateRandomScore();

        for (Integer score : assignment.getScores()) {
            Assertions.assertNotNull(score);
            Assertions.assertTrue(score >= 0 && score <= 100);
        }
    }

    @Test
    void assignmentToString_containsIdNameAndWeight() {
        Assignment assignment = new Assignment("Exam01", 30);

        Assertions.assertEquals(assignment.getAssignmentId() + " Exam01 (30.0%)", assignment.toString());
    }
}
