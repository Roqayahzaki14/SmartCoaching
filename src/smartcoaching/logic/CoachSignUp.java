package smartcoaching.logic;

import java.util.List;
import smartcoaching.frames.loginFrame;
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
        for (JTextField f : new JTextField[]{fullName, nationalId, email, phone, password, confirm}) {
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

            try (java.sql.Connection con
                    = smartcoaching.DBConnection.getConnection()) {

                String checkSql
                        = "SELECT email FROM public.\"Coach\" "
                        + "WHERE LOWER(email) = LOWER(?) "
                        + "UNION ALL "
                        + "SELECT email FROM public.\"Trainee\" "
                        + "WHERE LOWER(email) = LOWER(?)";

                try (java.sql.PreparedStatement ps
                        = con.prepareStatement(checkSql)) {

                    ps.setString(1, HintText.value(email));
                    ps.setString(2, HintText.value(email));

                    try (java.sql.ResultSet rs = ps.executeQuery()) {
                        if (rs.next()) {
                            JOptionPane.showMessageDialog(frame,
                                    "Email already exists.");
                            return;
                        }
                    }
                }

                String sql = "INSERT INTO public.\"Coach\" "
                        + "(full_name, national_id, email, phone, "
                        + "password, specialization) "
                        + "VALUES (?, ?, ?, ?, ?, ?)";

                try (java.sql.PreparedStatement ps
                        = con.prepareStatement(sql)) {

                    ps.setString(1, HintText.value(fullName));
                    ps.setString(2, HintText.value(nationalId));
                    ps.setString(3, HintText.value(email));
                    ps.setString(4, HintText.value(phone));
                    ps.setString(5, PasswordUtil.hash(
                            HintText.rawValue(password)));
                    ps.setString(6,
                            String.valueOf(specialization.getSelectedItem()));

                    ps.executeUpdate();
                }

                JOptionPane.showMessageDialog(frame,
                        "Account created successfully!");
                new loginFrame().setVisible(true);
frame.dispose();

            } catch (Exception e) {
                JOptionPane.showMessageDialog(frame,
                        "Database error: " + e.getMessage());
            }
        });
    }
}
