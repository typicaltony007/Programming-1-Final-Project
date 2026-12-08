import org.example.Address;
import org.example.Department;
import org.example.Student;
import org.junit.jupiter.api.Test;

public class StudentTest {
    @Test
    void registerCourseTest_General1() {

        Student student = new Student("asdf", Student.Gender.MALE,
                new Address(2020, "Main Ave", "Montreal", Address.Province.QC, "d08d7d"),
                new Department("Math"));


    }
}
