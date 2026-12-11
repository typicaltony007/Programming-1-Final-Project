import org.example.Department;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class DepartmentTest {
    @Test
    void isDepartmentNameValidTest_General1() {
        Department department = new Department("Math and Science");

        String expected = "Math And Science";
        String result = department.getDepartmentName();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void isDepartmentNameValidTest_General2() {
        Department department = new Department("Engineering");

        String expected = "Engineering";
        String result = department.getDepartmentName();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void isDepartmentNameValidTest_Edge1() {
        Department department = new Department("M@th and Sc13nc3");

        String expected = null;
        String result = department.getDepartmentName();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void isDepartmentNameValidTest_Edge2() {
        Department department = new Department("3ngin33ring");

        String expected = null;
        String result = department.getDepartmentName();

        Assertions.assertEquals(expected, result);
    }
}
