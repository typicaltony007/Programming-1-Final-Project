import org.example.Address;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class AddressTest {
    @Test
    void isPostalCodeValidTest_General1() {
        Address address = new Address(6769, "Main", "Montreal", Address.Province.QC, "d8g5h2");
        boolean expected = true;
        boolean result = address.getStreetNo() != 0 && address.getStreet() != null && address.getCity() != null && address.getProvince() != null && address.getPostalCode() != null;

        Assertions.assertEquals(expected, result);
    }

    @Test
    void isPostalCodeValidTest_General2() {
        Address address = new Address(6769, "Main", "Montreal", Address.Province.QC, "H7f9K1");
        boolean expected = true;
        boolean result = address.getStreetNo() != 0 && address.getStreet() != null && address.getCity() != null && address.getProvince() != null && address.getPostalCode() != null;

        Assertions.assertEquals(expected, result);
    }

    @Test
    void isPostalCodeValidTest_General3() {
        Address address = new Address(6769, "Main", "Montreal", Address.Province.QC, "5h2k1k");
        boolean expected = false;
        boolean result = address.getStreetNo() != 0 && address.getStreet() != null && address.getCity() != null && address.getProvince() != null && address.getPostalCode() != null;

        Assertions.assertEquals(expected, result);
    }

    @Test
    void isPostalCodeValidTest_General4() {
        Address address = new Address(6769, "Main", "Montreal", Address.Province.QC, "fdfysi");
        boolean expected = false;
        boolean result = address.getStreetNo() != 0 && address.getStreet() != null && address.getCity() != null && address.getProvince() != null && address.getPostalCode() != null;

        Assertions.assertEquals(expected, result);
    }

    @Test
    void isPostalCodeValidTest_Edge1() {
        Address address = new Address(6769, "Main", "Montreal", Address.Province.QC, "#f!J6g");
        boolean expected = false;
        boolean result = address.getStreetNo() != 0 && address.getStreet() != null && address.getCity() != null && address.getProvince() != null && address.getPostalCode() != null;

        Assertions.assertEquals(expected, result);
    }

    @Test
    void isPostalCodeValidTest_Edge2() {
        Address address = new Address(6769, "Main", "Montreal", Address.Province.QC, "d8g5h2");
        boolean expected = true;
        boolean result = address.getStreetNo() != 0 && address.getStreet() != null && address.getCity() != null && address.getProvince() != null && address.getPostalCode() != null;

        Assertions.assertEquals(expected, result);
    }
}
