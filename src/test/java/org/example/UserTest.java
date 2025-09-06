package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class UserTest {

    private User user;

    @BeforeEach
    void setUp() {
        user = new User("john_doe", "password123");
    }
    @Test
    void testSetGetEmail() {
        user.setEmail("john.doe@example.com");
        assertEquals("john.doe@example.com", user.getEmail(), "The email should be 'john.doe@example.com'.");
    }

    @Test
    void testGetUsername() {
        assertEquals("john_doe", user.getUsername(), "Username should be 'john_doe'.");
    }
    @Test
    void testSetGetFullName() {
        user.setFullName("John Doe");
        assertEquals("John Doe", user.getFullName(), "The full name should be 'John Doe'.");
    }
    @Test
    void testSetGetAddress() {
        user.setAddress("123 Main St.");
        assertEquals("123 Main St.", user.getAddress(), "The address should be '123 Main St.'.");
    }
    @Test
    void testSetGetPhone() {
        user.setPhone("123-456-7890");
        assertEquals("123-456-7890", user.getPhone(), "The phone number should be '123-456-7890'.");
    }
    @Test
    void testConstructor() {
        User user = new User("john_doe", "password123");
        assertEquals("john_doe", user.getUsername(), "Username should be 'john_doe'.");
        assertEquals("password123", user.getPassword(), "Password should be 'password123'.");
    }
    @Test
    void testSetNullEmail() {
        user.setEmail(null);
        assertNull(user.getEmail(), "Email should be null.");
    }

    @Test
    void testSetEmptyPhone() {
        user.setPhone("");
        assertEquals("", user.getPhone(), "Phone should be an empty string.");
    }

    @Test
    void testGetPassword() {
        assertEquals("password123", user.getPassword(), "Password should be 'password123'.");
    }
    @Test
    void testSetGetId() {
        user.setId(100L);
        assertEquals(100L, user.getId(), "ID should be 100.");
    }

    @Test
    void testSetGetUsername() {
        user.setUsername("new_username");
        assertEquals("new_username", user.getUsername(), "Username should be updated to 'new_username'.");
    }

    @Test
    void testSetGetPassword() {
        user.setPassword("new_password");
        assertEquals("new_password", user.getPassword(), "Password should be updated to 'new_password'.");
    }
    @Test
    void testSetNullUsername() {
        user.setUsername(null);
        assertNull(user.getUsername(), "Username should be null when set to null.");
    }

    @Test
    void testSetEmptyPassword() {
        user.setPassword("");
        assertEquals("", user.getPassword(), "Password should be empty when set to empty string.");
    }

}
