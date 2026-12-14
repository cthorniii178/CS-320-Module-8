import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ContactTest {
    @Test
    void createsValidContact() {
        Contact contact = new Contact("1234567890", "Alex", "Smith", "1234567890", "123 Main Street");
        assertAll(
            () -> assertEquals("1234567890", contact.getContactId()),
            () -> assertEquals("Alex", contact.getFirstName()),
            () -> assertEquals("Smith", contact.getLastName()),
            () -> assertEquals("1234567890", contact.getPhone()),
            () -> assertEquals("123 Main Street", contact.getAddress())
        );
    }

    @Test
    void rejectsInvalidId() {
        assertThrows(IllegalArgumentException.class, () -> new Contact(null, "Alex", "Smith", "1234567890", "Home"));
        assertThrows(IllegalArgumentException.class, () -> new Contact("12345678901", "Alex", "Smith", "1234567890", "Home"));
    }

    @Test
    void rejectsInvalidNames() {
        assertThrows(IllegalArgumentException.class, () -> new Contact("1", null, "Smith", "1234567890", "Home"));
        assertThrows(IllegalArgumentException.class, () -> new Contact("1", "ElevenChars", "Smith", "1234567890", "Home"));
        assertThrows(IllegalArgumentException.class, () -> new Contact("1", "Alex", null, "1234567890", "Home"));
        assertThrows(IllegalArgumentException.class, () -> new Contact("1", "Alex", "ElevenChars", "1234567890", "Home"));
    }

    @Test
    void rejectsInvalidPhones() {
        assertThrows(IllegalArgumentException.class, () -> new Contact("1", "Alex", "Smith", null, "Home"));
        assertThrows(IllegalArgumentException.class, () -> new Contact("1", "Alex", "Smith", "123456789", "Home"));
        assertThrows(IllegalArgumentException.class, () -> new Contact("1", "Alex", "Smith", "12345678901", "Home"));
        assertThrows(IllegalArgumentException.class, () -> new Contact("1", "Alex", "Smith", "12345abc90", "Home"));
    }

    @Test
    void rejectsInvalidAddress() {
        assertThrows(IllegalArgumentException.class, () -> new Contact("1", "Alex", "Smith", "1234567890", null));
        assertThrows(IllegalArgumentException.class, () -> new Contact("1", "Alex", "Smith", "1234567890", "x".repeat(31)));
    }

    @Test
    void acceptsBoundaryLengths() {
        Contact contact = new Contact("x".repeat(10), "a".repeat(10), "b".repeat(10), "0123456789", "c".repeat(30));
        assertEquals(30, contact.getAddress().length());
    }

    @Test
    void settersUpdateValidFieldsAndRejectInvalidChanges() {
        Contact contact = new Contact("1", "Alex", "Smith", "1234567890", "Home");
        contact.setFirstName("Jordan");
        contact.setLastName("Jones");
        contact.setPhone("0987654321");
        contact.setAddress("New Address");
        assertAll(
            () -> assertEquals("Jordan", contact.getFirstName()),
            () -> assertEquals("Jones", contact.getLastName()),
            () -> assertEquals("0987654321", contact.getPhone()),
            () -> assertEquals("New Address", contact.getAddress()),
            () -> assertEquals("1", contact.getContactId())
        );
        assertThrows(IllegalArgumentException.class, () -> contact.setFirstName(null));
        assertThrows(IllegalArgumentException.class, () -> contact.setLastName("x".repeat(11)));
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone("invalid"));
        assertThrows(IllegalArgumentException.class, () -> contact.setAddress("x".repeat(31)));
    }
}
