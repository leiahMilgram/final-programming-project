import org.example.Address;
import org.example.Department;
import org.example.util.Util;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class DepartmentTest {
    // isDepartmentNameValid

    @Test
    void isDepartmentNameValid_normalCase() {
        String departmentName = "Bob The Builder";
        boolean expected = true;
        boolean actual = Department.isDepartmentNameValid("Bob The Builder");

        Assertions.assertEquals(expected, actual);
    }

    @Test
    void isDepartmentNameValid_returnFalse() {
        String departmentName = "b8b The builder";
        boolean expected = false;
        boolean actual = Department.isDepartmentNameValid("b8b The builder");

        Assertions.assertEquals(expected, actual);
    }

    @Test
    void isDepartmentNameValid_null() {
        String departmentName = null;
        boolean expected = false;
        boolean actual = Department.isDepartmentNameValid(null);

        Assertions.assertEquals(expected, actual);
    }

    // the constructor

    @Test 
    void departmentConstructor_validName() {
        Department department = new Department("computer science");

        Assertions.assertEquals("Computer Science", department.getDepartmentName());
        Assertions.assertTrue(department.getDepartmentId().startsWith("D"));
        Assertions.assertEquals(3, department.getDepartmentId().length());
    }

    @Test
    void departmentConstructor_idIncreases() {
        Department first = new Department("Math");
        Department second = new Department("Physics");

        int firstNumber = Integer.parseInt(first.getDepartmentId().substring(1));
        int secondNumber = Integer.parseInt(second.getDepartmentId().substring(1));

        Assertions.assertEquals(firstNumber + 1, secondNumber);
    }

    @Test
    void departmentConstructor_invalidName() {
        Department department = new Department("Math 101");

        Assertions.assertNull(department.getDepartmentId());
        Assertions.assertNull(department.getDepartmentName());
    }
}

