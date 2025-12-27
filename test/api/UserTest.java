package api;
import org.junit.*;
import org.junit.Test;
import static org.junit.Assert.assertEquals;


public class UserTest {

    @Test
    public void testGettersAndSetters() {
        // Arrange
        String fullName = "test name";
        String username = "testUser";
        String password = "testPassword";
        String role = "admin";


        User user = new User(fullName,username, password, role);

        assertEquals(fullName, user.getFullName());
        assertEquals(username, user.getUsername());
        assertEquals(password, user.getPassword());
        assertEquals(role, user.getRole());

        String newfullName = "newName";
        String newUsername = "newTestUser";
        String newPassword = "newTestPassword";
        String newRole = "user";

        user.setFullName(newfullName);
        user.setUsername(newUsername);
        user.setPassword(newPassword);
        user.setRole(newRole);

        assertEquals(newfullName, user.getFullName());
        assertEquals(newUsername, user.getUsername());
        assertEquals(newPassword, user.getPassword());
        assertEquals(newRole, user.getRole());
    }
}

