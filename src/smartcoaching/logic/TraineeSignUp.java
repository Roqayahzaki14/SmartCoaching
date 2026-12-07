package smartcoaching.logic;

import java.util.List;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JRadioButton;
import javax.swing.JTextField;

public class TraineeSignUp {
    public static void attach(JFrame frame, JTextField fullName, JTextField nationalId,
            JTextField email, JTextField password, JTextField confirm,
            JComboBox<String> day, JComboBox<String> month, JComboBox<String> year,
            JRadioButton female, JRadioButton male, JButton signUpButton) {

        // The text already in each box becomes its hint text.
        for (JTextField f : new JTextField[] {fullName, nationalId, email, password, confirm}) {
            HintText.install(f, f.getText());
        }

        signUpButton.addActionListener(evt -> {
            String gender = female.isSelected() ? "Female" : (male.isSelected() ? "Male" : "");
            List<String> errors = RegistrationValidator.validateTrainee(
                    HintText.value(fullName), HintText.value(nationalId), HintText.value(email),
                    HintText.rawValue(password), HintText.rawValue(confirm),
                    String.valueOf(day.getSelectedItem()), String.valueOf(month.getSelectedItem()),
                    String.valueOf(year.getSelectedItem()), gender);
            if (!errors.isEmpty()) {
                JOptionPane.showMessageDialog(frame, String.join("\n", errors),
                        "Please fix the following", JOptionPane.WARNING_MESSAGE);
                return;
            }
            // All inputs are valid.
            // Randa: save the trainee here. Save PasswordUtil.hash(password), never the
            // password itself, and refuse an email that already exists.
            JOptionPane.showMessageDialog(frame, "All inputs are valid.");
        });
    }
}
