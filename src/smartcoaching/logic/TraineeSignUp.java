package smartcoaching.logic;

import java.util.List;
import smartcoaching.frames.loginFrame;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import smartcoaching.DBConnection;
import java.sql.*;
import java.time.LocalDate;

public class TraineeSignUp {

    public static void attach(JFrame frame, JTextField fullName, JTextField nationalId,
            JTextField email, JTextField password, JTextField confirm,
            JComboBox<String> day, JComboBox<String> month, JComboBox<String> year,
            JRadioButton female, JRadioButton male, JButton signUpButton) {

        // The text already in each box becomes its hint text.
        for (JTextField f : new JTextField[]{fullName, nationalId, email, password, confirm}) {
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
            try (Connection con = DBConnection.getConnection()) {

                String mail = HintText.value(email);
                String check = "SELECT 1 FROM public.\"Trainee\" "
                        + "WHERE LOWER(TRIM(email)) = LOWER(TRIM(?)) "
                        + "UNION ALL "
                        + "SELECT 1 FROM public.\"Coach\" "
                        + "WHERE LOWER(TRIM(email)) = LOWER(TRIM(?))";
                
                try (PreparedStatement ps = con.prepareStatement(check)) {
                    ps.setString(1, mail);
                    ps.setString(2, mail);

                    try (ResultSet rs = ps.executeQuery()) {
                        if (rs.next()) {
                            JOptionPane.showMessageDialog(frame,
                                    "Email already exists.");
                            return;
                        }
                    }
                }

                LocalDate birth = LocalDate.of(
                        Integer.parseInt(year.getSelectedItem().toString()),
                        Integer.parseInt(month.getSelectedItem().toString()),
                        Integer.parseInt(day.getSelectedItem().toString()));

                String sql = "INSERT INTO public.\"Trainee\" "
                        + "(name, national_id, email, password, "
                        + "\"birthDate\", gender) "
                        + "VALUES (?, ?, ?, ?, ?, ?)";

                try (PreparedStatement ps = con.prepareStatement(sql)) {
                    ps.setString(1, HintText.value(fullName));
                    ps.setString(2, HintText.value(nationalId));
                    ps.setString(3, mail);
                    ps.setString(4, PasswordUtil.hash(HintText.rawValue(password)));
                    ps.setDate(5, Date.valueOf(birth));
                    ps.setString(6, gender);

                    ps.executeUpdate();
                }

                JOptionPane.showMessageDialog(frame,
                        "Account created successfully!");
new loginFrame().setVisible(true);
frame.dispose();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(frame, "Registration failed: " + e.getMessage());
            }
        });
    }
}
