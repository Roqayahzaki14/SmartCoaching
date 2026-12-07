package smartcoaching.frames;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import smartcoaching.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class TraineeAccountFrame extends JFrame {

    private final Color darkGreen = new Color(57, 69, 46);
    private final Color green = new Color(101, 116, 81);
    private final Color beige = new Color(250, 245, 241);

    private JTextField nameField;
    private JTextField emailField;
    private JTextField birthField;
    private JTextField genderField;
    private JTextField heightField;
    private JTextField weightField;
    private int traineeId;
    private JLabel welcome;

    public TraineeAccountFrame(int traineeId) {

        this.traineeId = traineeId;

        setTitle("Smart Coaching - Trainee");
        setSize(820, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLayout(null);

        getContentPane().setBackground(beige);

        // Sidebar
        JPanel sidebar = new JPanel(null);
        sidebar.setBackground(darkGreen);
        sidebar.setBounds(0, 0, 195, 650);
        add(sidebar);

        JLabel logo = new JLabel(
                "<html><center>Smart<br>Coaching</center></html>",
                SwingConstants.CENTER);

        logo.setFont(new Font("Serif", Font.BOLD, 28));
        logo.setForeground(Color.WHITE);
        logo.setBounds(10, 25, 175, 80);
        sidebar.add(logo);

        JSeparator separator = new JSeparator();
        separator.setBounds(20, 115, 155, 2);
        sidebar.add(separator);

        // Current page
        JLabel account = new JLabel("My Account");
        account.setFont(new Font("SansSerif", Font.BOLD, 16));
        account.setForeground(Color.WHITE);
        account.setBackground(green);
        account.setOpaque(true);
        account.setBorder(new EmptyBorder(0, 20, 0, 0));
        account.setBounds(10, 140, 175, 45);
        account.setIcon(new SidebarIcon("account"));
        account.setIconTextGap(10);
        sidebar.add(account);

        JButton search = sidebarButton("Search Plans", 200);
        JButton purchases = sidebarButton("Purchases", 260);
        JButton logout = sidebarButton("Log out", 540);
        search.setIcon(new SidebarIcon("search"));
        search.setIconTextGap(10);
        sidebar.add(search);
        purchases.setIcon(new SidebarIcon("purchases"));
        purchases.setIconTextGap(10);
        sidebar.add(purchases);
        logout.setIcon(new SidebarIcon("logout"));
        logout.setIconTextGap(10);
        sidebar.add(logout);

        // Welcome title
        welcome = new JLabel("Hello, Trainee!");
        welcome.setFont(new Font("Serif", Font.BOLD, 30));
        welcome.setForeground(darkGreen);
        welcome.setBounds(225, 25, 550, 45);
        add(welcome);

        JLabel subtitle = new JLabel("Welcome to Smart Coaching");
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 14));
        subtitle.setForeground(Color.GRAY);
        subtitle.setBounds(225, 70, 550, 25);
        add(subtitle);

        // Account panel
        JPanel accountPanel = new JPanel(null);
        accountPanel.setBackground(Color.WHITE);
        accountPanel.setBounds(220, 115, 565, 470);
        accountPanel.setBorder(
                BorderFactory.createLineBorder(
                        new Color(225, 222, 213)));
        add(accountPanel);

        JLabel profileIcon = new JLabel() {

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                Graphics2D g2 = (Graphics2D) g.create();

                g2.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);

                g2.setColor(beige);
                g2.fillOval(15, 2, 75, 75);

                g2.setColor(green);
                g2.setStroke(new BasicStroke(2));
                g2.drawOval(15, 2, 75, 75);

                g2.fillOval(41, 15, 23, 23);
                g2.fillRoundRect(29, 42, 47, 26, 25, 25);

                g2.dispose();
            }
        };

        profileIcon.setBounds(230, 10, 105, 80);
        accountPanel.add(profileIcon);

        JLabel title = new JLabel(
                "Personal Information",
                SwingConstants.CENTER);

        title.setFont(new Font("Serif", Font.BOLD, 25));
        title.setForeground(darkGreen);
        title.setBounds(20, 90, 525, 40);
        accountPanel.add(title);

        // Personal information
        nameField = addField(accountPanel,
                "Full Name", 25, 145);

        emailField = addField(accountPanel,
                "Email", 290, 145);

        birthField = addField(accountPanel,
                "Date of Birth", 25, 225);

        genderField = addField(accountPanel,
                "Gender", 290, 225);

        heightField = addField(accountPanel,
                "Height (cm)", 25, 305);

        weightField = addField(accountPanel,
                "Weight (kg)", 290, 305);

        JButton edit = new JButton("Edit Profile");
        edit.setFont(new Font("SansSerif", Font.BOLD, 15));
        edit.setBackground(green);
        edit.setForeground(Color.WHITE);
        edit.setFocusPainted(false);
        edit.setBorderPainted(false);
        edit.setCursor(new Cursor(Cursor.HAND_CURSOR));
        edit.setBounds(25, 400, 245, 40);
        edit.setIcon(new SidebarIcon("edit"));
        edit.setHorizontalTextPosition(SwingConstants.LEFT);
        edit.setIconTextGap(10);
        accountPanel.add(edit);

        JButton changePassword = new JButton("Change Password");
        changePassword.setFont(new Font("SansSerif", Font.BOLD, 15));
        changePassword.setBackground(new Color(225, 231, 215));
        changePassword.setForeground(darkGreen);
        changePassword.setBorderPainted(false);
        changePassword.setFocusPainted(false);
        changePassword.setCursor(new Cursor(Cursor.HAND_CURSOR));
        changePassword.setBounds(290, 400, 245, 40);
        changePassword.setIcon(new SidebarIcon("lock"));
        changePassword.setHorizontalTextPosition(SwingConstants.LEFT);
        changePassword.setIconTextGap(10);
        accountPanel.add(changePassword);

        // Logout
        logout.addActionListener(e -> {
            new loginFrame().setVisible(true);
            dispose();
        });

        // Temporary actions
        search.addActionListener(e -> {
            new TraineeSearchPlansFrame(traineeId).setVisible(true);
            dispose();
        });
        purchases.addActionListener(e -> {
            new TraineePurchasesFrame(traineeId).setVisible(true);
            dispose();
        });

        edit.addActionListener(e -> editProfile());
        changePassword.addActionListener(e -> changePassword());
        loadTraineeData();
    }

    private void changePassword() {

        JDialog dialog = new JDialog(this, "Change Password", true);
        dialog.setSize(440, 460);
        dialog.setResizable(false);
        dialog.setLocationRelativeTo(this);
        dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(null);
        panel.setBackground(beige);
        dialog.setContentPane(panel);

        JLabel title = new JLabel("Change Password");
        title.setFont(new Font("Serif", Font.BOLD, 28));
        title.setForeground(darkGreen);
        title.setBounds(25, 15, 375, 40);
        panel.add(title);

        JLabel subtitle = new JLabel("Keep your account secure.");
        subtitle.setForeground(Color.GRAY);
        subtitle.setBounds(25, 55, 375, 25);
        panel.add(subtitle);

        String[] labels = {
            "Current Password",
            "New Password",
            "Confirm New Password"
        };

        JPasswordField[] fields = new JPasswordField[3];

        for (int i = 0; i < 3; i++) {

            int y = 95 + i * 75;

            JLabel label = new JLabel(labels[i]);
            label.setFont(new Font("SansSerif", Font.BOLD, 13));
            label.setForeground(darkGreen);
            label.setBounds(25, y, 375, 20);
            panel.add(label);

            fields[i] = new JPasswordField();
            fields[i].setBackground(Color.WHITE);
            fields[i].setEchoChar('*');
            fields[i].setBorder(new EmptyBorder(0, 12, 0, 12));
            fields[i].setBounds(25, y + 25, 375, 35);
            panel.add(fields[i]);
        }

        JButton save = new JButton("Save Changes");
        save.setBackground(green);
        save.setForeground(Color.WHITE);
        save.setFont(new Font("SansSerif", Font.BOLD, 15));
        save.setBorderPainted(false);
        save.setFocusPainted(false);
        save.setBounds(25, 330, 375, 40);
        panel.add(save);

        JButton cancel = new JButton("Cancel");
        cancel.setBackground(beige);
        cancel.setForeground(darkGreen);
        cancel.setBorder(BorderFactory.createLineBorder(green));
        cancel.setFocusPainted(false);
        cancel.setBounds(25, 380, 375, 30);
        panel.add(cancel);

        save.addActionListener(e -> {

            String current = new String(fields[0].getPassword());
            String newPass = new String(fields[1].getPassword());
            String confirm = new String(fields[2].getPassword());

            if (current.isEmpty() || newPass.isEmpty()
                    || confirm.isEmpty()) {
                JOptionPane.showMessageDialog(dialog,
                        "Please fill in all fields.");
                return;
            }

            if (newPass.length() < 8
                    || !newPass.matches(".*[A-Za-z].*")
                    || !newPass.matches(".*[0-9].*")) {
                JOptionPane.showMessageDialog(dialog,
                        "Password must contain at least 8 characters, letters and numbers.");
                return;
            }

            if (!newPass.equals(confirm)) {
                JOptionPane.showMessageDialog(dialog,
                        "Passwords do not match.");
                return;
            }

            if (current.equals(newPass)) {
                JOptionPane.showMessageDialog(dialog,
                        "New password must be different.");
                return;
            }
            try (Connection con = DBConnection.getConnection()) {

                String sql = "SELECT password FROM public.\"Trainee\" "
                        + "WHERE trainee_id = ?";

                String oldHash;

                try (PreparedStatement ps = con.prepareStatement(sql)) {

                    ps.setInt(1, traineeId);

                    try (ResultSet rs = ps.executeQuery()) {

                        if (!rs.next()) {
                            return;
                        }

                        oldHash = rs.getString("password");
                    }
                }

                if (!smartcoaching.logic.PasswordUtil.verify(current, oldHash)) {

                    JOptionPane.showMessageDialog(dialog,
                            "Current password is incorrect.");
                    return;
                }

                String newHash
                        = smartcoaching.logic.PasswordUtil.hash(newPass);

                String update = "UPDATE public.\"Trainee\" "
                        + "SET password = ? WHERE trainee_id = ? "
                        + "AND password = ?";

                try (PreparedStatement ps = con.prepareStatement(update)) {

                    ps.setString(1, newHash);
                    ps.setInt(2, traineeId);
                    ps.setString(3, oldHash);

                    if (ps.executeUpdate() == 1) {

                        JOptionPane.showMessageDialog(dialog,
                                "Password changed successfully!");

                        dialog.dispose();

                    } else {
                        JOptionPane.showMessageDialog(dialog,
                                "Password could not be updated.");
                    }
                }

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(dialog,
                        "Error changing password.");

                ex.printStackTrace();
            }
        });

        cancel.addActionListener(e -> dialog.dispose());

        dialog.setVisible(true);
    }

    private void editProfile() {

        JTextField name = new JTextField(nameField.getText());

        JTextField height = new JTextField(
                heightField.getText().equals("Not provided")
                ? "" : heightField.getText());

        JTextField weight = new JTextField(
                weightField.getText().equals("Not provided")
                ? "" : weightField.getText());

        JPanel panel = new JPanel(new GridLayout(0, 1, 5, 5));
        panel.setBackground(beige);

        panel.add(new JLabel("Full Name"));
        panel.add(name);

        panel.add(new JLabel("Height (cm) - Optional"));
        panel.add(height);

        panel.add(new JLabel("Weight (kg) - Optional"));
        panel.add(weight);

        int result = JOptionPane.showConfirmDialog(
                this, panel, "Edit Profile",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE);

        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        if (name.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Name cannot be empty.");
            return;
        }

        try {

            Float h = height.getText().trim().isEmpty()
                    ? null : Float.parseFloat(height.getText().trim());

            Integer w = weight.getText().trim().isEmpty()
                    ? null : Integer.parseInt(weight.getText().trim());

            if ((h != null && (!Float.isFinite(h) || h <= 0))
                    || (w != null && w <= 0)) {

                JOptionPane.showMessageDialog(this,
                        "Please enter valid positive numbers.");
                return;
            }

            String sql = "UPDATE public.\"Trainee\" "
                    + "SET name = ?, height = ?, weight = ? "
                    + "WHERE trainee_id = ?";

            try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, name.getText().trim());
                ps.setObject(2, h, java.sql.Types.REAL);
                ps.setObject(3, w, java.sql.Types.INTEGER);
                ps.setInt(4, traineeId);

                if (ps.executeUpdate() == 1) {

                    loadTraineeData();

                    JOptionPane.showMessageDialog(this,
                            "Profile updated successfully!");

                } else {
                    JOptionPane.showMessageDialog(this,
                            "Profile could not be updated.");
                }
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this,
                    "Please enter valid numbers.");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Error updating profile.");

            e.printStackTrace();
        }
    }

    private void loadTraineeData() {

        String sql = "SELECT * FROM public.\"Trainee\" "
                + "WHERE trainee_id = ?";

        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, traineeId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    nameField.setText(rs.getString("name"));
                    welcome.setText("Hello, " + rs.getString("name") + "!");
                    emailField.setText(rs.getString("email"));
                    birthField.setText(rs.getString("birthDate"));
                    genderField.setText(rs.getString("gender"));
                    heightField.setText(rs.getString("height") == null
                            ? "Not provided" : rs.getString("height"));

                    weightField.setText(rs.getString("weight") == null
                            ? "Not provided" : rs.getString("weight"));
                }
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Error loading account information.");
            e.printStackTrace();
        }
    }

    private JButton sidebarButton(String text, int y) {

        JButton button = new JButton(text);

        button.setFont(new Font("SansSerif", Font.PLAIN, 16));
        button.setForeground(Color.WHITE);
        button.setBackground(darkGreen);

        button.setContentAreaFilled(false);
        button.setOpaque(true);
        button.setBorderPainted(false);
        button.setFocusPainted(false);

        button.setBorder(new EmptyBorder(0, 20, 0, 0));
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBounds(10, y, 175, 45);

        return button;
    }

    private JTextField addField(JPanel panel,
            String label, int x, int y) {

        JLabel fieldLabel = new JLabel(label);
        fieldLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
        fieldLabel.setForeground(green);
        fieldLabel.setBounds(x, y, 245, 20);
        panel.add(fieldLabel);

        JTextField field = new JTextField();
        field.setFont(new Font("SansSerif", Font.PLAIN, 14));
        field.setBackground(beige);
        field.setEditable(false);
        field.setBounds(x, y + 25, 245, 35);

        field.setBorder(new EmptyBorder(0, 12, 0, 12));
        field.setForeground(darkGreen);
        field.setBackground(new Color(245, 243, 238));
        panel.add(field);

        return field;
    }
}
