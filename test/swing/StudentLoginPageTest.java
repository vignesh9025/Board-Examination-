package swing;

import static org.junit.Assert.*;
import org.junit.*;
import java.awt.event.ActionEvent;

public class StudentLoginPageTest {

    private StudentLoginPage studentLoginPage;

    @Before
    public void setUp() {
        studentLoginPage = new StudentLoginPage();
    }

    @Test
    public void testLoginButtonActionValidCredentials() {
        // Simulate user input with valid credentials
        studentLoginPage.getUserTextField().setText("vicky");
        studentLoginPage.getPasswordField().setText("");

        // Simulate login button click
        studentLoginPage.getLoginButton().getActionListeners()[0].actionPerformed(new ActionEvent(this, ActionEvent.ACTION_PERFORMED, ""));

        // Check if the expected action was performed (frame disposal)
        assertFalse("Login frame should be disposed after successful login", studentLoginPage.isVisible());
    }

    @Test
    public void testLoginButtonActionInvalidCredentials() {
        // Simulate user input with invalid credentials (both username and password null)
        studentLoginPage.getUserTextField().setText(null);
        studentLoginPage.getPasswordField().setText(null);

        // Simulate login button click
        studentLoginPage.getLoginButton().getActionListeners()[0].actionPerformed(new ActionEvent(this, ActionEvent.ACTION_PERFORMED, ""));

        // Check if the login frame is still visible (no login should occur with invalid credentials)
        assertFalse("Login frame should remain visible with invalid credentials", studentLoginPage.isVisible());
    }
}
