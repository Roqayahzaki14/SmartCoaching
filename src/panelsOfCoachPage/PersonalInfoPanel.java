 
package panelsOfCoachPage;
import java.awt.*;
import java.sql.*;
import javax.swing.*;
import smartcoaching.DBConnection;
import smartcoaching.logic.PasswordUtil;
import smartcoaching.logic.Session;

/**
 *
 * @author roqayahzaki
 */
public class PersonalInfoPanel extends javax.swing.JPanel {

    private final JTextField nameField = new JTextField();
    private final JTextField emailField = new JTextField();
    private final JTextField idField = new JTextField();
    private final JTextField phoneField = new JTextField();
    private final JTextField specField = new JTextField();
    private final JButton editBtn = new JButton("Edit Profile");
    private final JButton passBtn = new JButton("Change Password");

    /**
     * Creates new form PersonalInfoPanel
     */
    public PersonalInfoPanel() {
        initComponents();
        removeAll();
        setBackground(new Color(250, 245, 241));
        setLayout(new GridBagLayout());

        JPanel form = new JPanel(new GridLayout(0, 1, 0, 6));
        form.setBackground(Color.WHITE);
        form.setBorder(BorderFactory.createEmptyBorder(24, 30, 24, 30));
        JLabel title = new JLabel("Personal Information");
        title.setFont(new Font("Serif", Font.BOLD, 25));
        title.setForeground(new Color(57, 69, 46));
        form.add(title);
        addRow(form, "Full Name", nameField);
        addRow(form, "Email", emailField);
        addRow(form, "National ID", idField);
        addRow(form, "Phone", phoneField);
        addRow(form, "Specialization", specField);

        JPanel buttons = new JPanel(new GridLayout(1, 2, 10, 0));
        buttons.setOpaque(false);
        editBtn.setBackground(new Color(101, 116, 81));
        editBtn.setForeground(Color.WHITE);
        passBtn.setBackground(new Color(225, 231, 215));
        passBtn.setForeground(new Color(57, 69, 46));
        for (JButton b : new JButton[]{editBtn, passBtn}) {
            b.setOpaque(true); b.setBorderPainted(false); b.setFocusPainted(false);
            b.setEnabled(false);
            buttons.add(b);
        }
        form.add(buttons);
        add(form);

        editBtn.addActionListener(e -> editProfile());
        passBtn.addActionListener(e -> changePassword());
        loadData();
    }

    private void addRow(JPanel p, String label, JTextField f) {
        JLabel l = new JLabel(label);
        l.setForeground(new Color(101, 116, 81));
        l.setFont(new Font("SansSerif", Font.BOLD, 13));
        f.setEditable(false);
        f.setBackground(new Color(245, 243, 238));
        f.setColumns(24);
        p.add(l);
        p.add(f);
    }

    private int coachId() { return Session.getUser().getId(); }

    private void loadData() {
        if (Session.getUser() == null) return;
        new SwingWorker<String[], Void>() {
            @Override protected String[] doInBackground() throws Exception {
                String sql = "SELECT full_name, email, national_id, phone, specialization "
                        + "FROM public.\"Coach\" WHERE coach_id = ?";
                try (Connection con = DBConnection.getConnection();
                     PreparedStatement ps = con.prepareStatement(sql)) {
                    ps.setInt(1, coachId());
                    try (ResultSet rs = ps.executeQuery()) {
                        if (rs.next()) return new String[]{rs.getString(1), rs.getString(2),
                            rs.getString(3), rs.getString(4), rs.getString(5)};
                    }
                }
                return null;
            }
            @Override protected void done() {
                try {
                    String[] d = get();
                    if (d == null) return;
                    nameField.setText(d[0]); emailField.setText(d[1]); idField.setText(d[2]);
                    phoneField.setText(d[3]); specField.setText(d[4]);
                    editBtn.setEnabled(true); passBtn.setEnabled(true);
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(PersonalInfoPanel.this, "Error loading your information.");
                }
            }
        }.execute();
    }

    private void editProfile() {
        JTextField name = new JTextField(nameField.getText());
        JTextField phone = new JTextField(phoneField.getText());
        JComboBox<String> spec = new JComboBox<>(new String[]{"Yoga", "Sports", "Life", "Cross Fit"});
        spec.setSelectedItem(specField.getText());
        Object[] fields = {"Full Name", name, "Phone", phone, "Specialization", spec};
        if (JOptionPane.showConfirmDialog(this, fields, "Edit Profile",
                JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION) return;
        if (name.getText().trim().isEmpty() || phone.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Name and phone cannot be empty.");
            return;
        }
        String sql = "UPDATE public.\"Coach\" SET full_name = ?, phone = ?, specialization = ? WHERE coach_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, name.getText().trim());
            ps.setString(2, phone.getText().trim());
            ps.setString(3, (String) spec.getSelectedItem());
            ps.setInt(4, coachId());
            if (ps.executeUpdate() == 1) {
                loadData();
                JOptionPane.showMessageDialog(this, "Profile updated successfully!");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error updating profile.");
        }
    }

    private void changePassword() {
        JPasswordField current = new JPasswordField();
        JPasswordField password = new JPasswordField();
        JPasswordField confirm = new JPasswordField();
        Object[] fields = {"Current Password", current, "New Password", password, "Confirm New Password", confirm};
        if (JOptionPane.showConfirmDialog(this, fields, "Change Password",
                JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION) return;
        String oldPass = new String(current.getPassword());
        String newPass = new String(password.getPassword());
        if (oldPass.isEmpty() || newPass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields.");
            return;
        }
        if (newPass.length() < 8 || !newPass.matches(".*[A-Za-z].*") || !newPass.matches(".*[0-9].*")) {
            JOptionPane.showMessageDialog(this, "Password must contain at least 8 characters, letters and numbers.");
            return;
        }
        if (!newPass.equals(new String(confirm.getPassword())) || newPass.equals(oldPass)) {
            JOptionPane.showMessageDialog(this, "Check your new password and confirmation.");
            return;
        }
        try (Connection con = DBConnection.getConnection()) {
            String oldHash;
            try (PreparedStatement ps = con.prepareStatement(
                    "SELECT password FROM public.\"Coach\" WHERE coach_id = ?")) {
                ps.setInt(1, coachId());
                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next()) return;
                    oldHash = rs.getString(1);
                }
            }
            if (!PasswordUtil.verify(oldPass, oldHash)) {
                JOptionPane.showMessageDialog(this, "Current password is incorrect.");
                return;
            }
            try (PreparedStatement ps = con.prepareStatement(
                    "UPDATE public.\"Coach\" SET password = ? WHERE coach_id = ?")) {
                ps.setString(1, PasswordUtil.hash(newPass));
                ps.setInt(2, coachId());
                ps.executeUpdate();
            }
            JOptionPane.showMessageDialog(this, "Password changed successfully!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error changing password.");
        }
    

    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setBackground(new java.awt.Color(250, 245, 241));
        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
