package swing;

import static org.junit.Assert.*;
import org.junit.*;
import java.awt.event.ActionEvent;

public class StudentMarkSheetTest {

    private StudentMarkSheet studentMarkSheet;

    @Before
    public void setUp() {
        studentMarkSheet = new StudentMarkSheet();
    }
    @Test
    public void testSubmitButtonAction() {
        // Set values for roll number, name, and DOB fields
        studentMarkSheet.getJtxtRollNo().setText("2005");
        studentMarkSheet.getJtxtName().setText("sunbeam");
        studentMarkSheet.getJtxtDOB().setText("2005");

        // Simulate clicking the submit button
        studentMarkSheet.getSubmitButton().doClick();

        // Check if the table model has been updated after clicking submit
        assertNotNull("Table model should not be null after submitting", studentMarkSheet.getTable().getModel());
    }

        @Test
        public void testResetButtonAction() {
            // Set values for roll number, name, and DOB fields
            studentMarkSheet.getJtxtRollNo().setText("2005");
            studentMarkSheet.getJtxtName().setText("sunbeam");
            studentMarkSheet.getJtxtDOB().setText("2005");

            // Simulate clicking the reset button
            studentMarkSheet.getResetButton().doClick();
        

            // Check if the roll number, name, and DOB fields have been cleared after clicking reset
            assertEquals("Roll number field should be empty after reset", "", studentMarkSheet.getJtxtRollNo().getText());
            assertEquals("Name field should be empty after reset", "", studentMarkSheet.getJtxtName().getText());
            assertEquals("DOB field should be empty after reset", "", studentMarkSheet.getJtxtDOB().getText());
        }

    @Test
    public void testLogoutButtonAction() {
        // Simulate clicking the logout button
        studentMarkSheet.getLogoutButton().doClick();

        // Check if the logout dialog is displayed
        assertFalse("Logout dialog should be displayed when clicking logout", studentMarkSheet.getFrame().isVisible());
    }
}
