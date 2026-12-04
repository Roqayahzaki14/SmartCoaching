package smartcoaching.logic;

import java.util.List;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class CoachSignUp {
    public static void attach(JFrame frame, JTextField fullName, JTextField nationalId,
            JTextField email, JTextField phone, JTextField password, JTextField confirm,
            JComboBox<String> specialization, JButton signUpButton) {

        // The text already in each box becomes its hint text.
        for (JTextField f : new JTextField[] {fullName, nationalId, email, phone, password, confirm}) {
            HintText.install(f, f.getText());
        }

        signUpButton.addActionListener(evt -> {
            List<String> errors = RegistrationValidator.validateCoach(
                    HintText.value(fullName), HintText.value(nationalId), HintText.value(email),
                    HintText.value(phone), HintText.rawValue(password), HintText.rawValue(confirm),
                    String.valueOf(specialization.getSelectedItem()));
            if (!errors.isEmpty()) {
                JOptionPane.showMessageDialog(frame, String.join("\n", errors),
                        "Please fix the following", JOptionPane.WARNING_MESSAGE);
                return;
            }
            // All inputs are valid.
            // Randa: save the coach here. Save PasswordUtil.hash(password), never the
            // password itself, and refuse an email that already exists.
            JOptionPane.showMessageDialog(frame, "All inputs are valid.");
        });
    }
}