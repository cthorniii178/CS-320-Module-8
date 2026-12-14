import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ContactServiceTest {
    private ContactService service;
    private Contact contact;

    @BeforeEach
    void setUp() {
        service = new ContactService();
        contact = new Contact("1", "Alex", "Smith", "1234567890", "Home");
    }

    @Test
    void addsAndFindsContact() {
        service.addContact(contact);
        assertSame(contact, service.getContact("1"));
    }

    @Test
    void rejectsDuplicateIdAndNullContact() {
        service.addContact(contact);
        assertThrows(IllegalArgumentException.class, () -> service.addContact(new Contact("1", "Jane", "Doe", "0987654321", "Office")));
        assertThrows(IllegalArgumentException.class, () -> service.addContact(null));
    }

    @Test
    void deletesContactById() {
        service.addContact(contact);
        service.deleteContact("1");
        assertThrows(IllegalArgumentException.class, () -> service.getContact("1"));
    }

    @Test
    void rejectsDeletingUnknownContact() {
        assertThrows(IllegalArgumentException.class, () -> service.deleteContact("missing"));
    }

    @Test
    void updatesEachAllowedField() {
        service.addContact(contact);
        service.updateFirstName("1", "Jordan");
        service.updateLastName("1", "Jones");
        service.updatePhone("1", "0987654321");
        service.updateAddress("1", "New Address");
        assertAll(
            () -> assertEquals("Jordan", service.getContact("1").getFirstName()),
            () -> assertEquals("Jones", service.getContact("1").getLastName()),
            () -> assertEquals("0987654321", service.getContact("1").getPhone()),
            () -> assertEquals("New Address", service.getContact("1").getAddress()),
            () -> assertEquals("1", service.getContact("1").getContactId())
        );
    }

    @Test
    void rejectsInvalidUpdates() {
        service.addContact(contact);
        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName("1", null));
        assertThrows(IllegalArgumentException.class, () -> service.updateLastName("1", "x".repeat(11)));
        assertThrows(IllegalArgumentException.class, () -> service.updatePhone("1", "123"));
        assertThrows(IllegalArgumentException.class, () -> service.updateAddress("1", "x".repeat(31)));
    }

    @Test
    void rejectsUpdatesToUnknownContact() {
        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName("missing", "Alex"));
        assertThrows(IllegalArgumentException.class, () -> service.updateLastName("missing", "Smith"));
        assertThrows(IllegalArgumentException.class, () -> service.updatePhone("missing", "1234567890"));
        assertThrows(IllegalArgumentException.class, () -> service.updateAddress("missing", "Home"));
    }
}
