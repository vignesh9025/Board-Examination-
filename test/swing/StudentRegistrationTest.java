package swing;

import java.awt.Container;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JFrame;


import org.junit.Before;
import org.junit.Test;

public class StudentRegistrationTest {
    
    private StudentRegistration studentRegistration;

    @Before
    public void setUp() {
        studentRegistration = new StudentRegistration();
        studentRegistration.setVisible(true);
    }


    @Test
    public void testButtonFont() {
        JButton btnNewButton = studentRegistration.getBtnNewButton();
        Font font = btnNewButton.getFont();
        assertEquals(Font.PLAIN, font.getStyle());
        assertEquals(22, font.getSize());
    }

    @Test
    public void testLabelFont() {
        JLabel lblNewUserRegister = studentRegistration.getLblNewUserRegister();
        assertNotNull("Label should not be null", lblNewUserRegister);
        if (lblNewUserRegister != null) {
            Font font = lblNewUserRegister.getFont();
            assertNotNull("Font should not be null", font);
            if (font != null) {
                assertEquals(Font.PLAIN, font.getStyle());
                assertEquals(42, font.getSize());
            }
        }
    }

    @Test
    public void testTextFieldsEditable() {
        assertTrue(studentRegistration.getFirstname().isEditable());
        assertTrue(studentRegistration.getLastName().isEditable());
        assertTrue(studentRegistration.getEmail().isEditable());
        assertTrue(studentRegistration.getfathersname().isEditable());
        assertTrue(studentRegistration.getmothersname().isEditable());
        assertTrue(studentRegistration.getUsername().isEditable());
        assertTrue(studentRegistration.getMob().isEditable());
        assertTrue(studentRegistration.getAadhar().isEditable());
    }
}
