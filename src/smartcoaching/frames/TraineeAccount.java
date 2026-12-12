package smartcoaching.frames;

import javax.swing.*;
import java.sql.*;
import smartcoaching.DBConnection;
import smartcoaching.logic.PasswordUtil;

public class TraineeAccount extends JFrame {
    private int traineeId;

    public TraineeAccount() {
        initComponents();
        
        searchButton.setBorderPainted(false); searchButton.setContentAreaFilled(false); searchButton.setOpaque(false); searchButton.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        purchasesButton.setBorderPainted(false); purchasesButton.setContentAreaFilled(false); purchasesButton.setOpaque(false); purchasesButton.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        logoutButton.setBorderPainted(false); logoutButton.setContentAreaFilled(false); logoutButton.setOpaque(false); logoutButton.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        helpButton.setBorderPainted(false); helpButton.setContentAreaFilled(false); helpButton.setOpaque(false); helpButton.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        
        editButton.setBorderPainted(false); editButton.setContentAreaFilled(true); editButton.setOpaque(true);
        passwordButton.setBorderPainted(false); passwordButton.setContentAreaFilled(true); passwordButton.setOpaque(true);
        setLocationRelativeTo(null);
    }

    public TraineeAccount(int traineeId) {
        this();
        this.traineeId = traineeId;
        loadTraineeData();
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new TraineeAccount(1).setVisible(true));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainPanel = new javax.swing.JPanel();
        sidePanel = new javax.swing.JPanel();
        logoLabel = new javax.swing.JLabel();
        separator = new javax.swing.JSeparator();
        accountLabel = new javax.swing.JLabel();
        searchButton = new javax.swing.JButton();
        purchasesButton = new javax.swing.JButton();
        logoutButton = new javax.swing.JButton();
        helpButton = new javax.swing.JButton();
        welcome = new javax.swing.JLabel();
        subtitle = new javax.swing.JLabel();
        accountPanel = new javax.swing.JPanel();
        titleLabel = new javax.swing.JLabel();
        nameLabel = new javax.swing.JLabel();
        nameField = new javax.swing.JTextField();
        emailLabel = new javax.swing.JLabel();
        emailField = new javax.swing.JTextField();
        birthLabel = new javax.swing.JLabel();
        birthField = new javax.swing.JTextField();
        genderLabel = new javax.swing.JLabel();
        genderField = new javax.swing.JTextField();
        heightLabel = new javax.swing.JLabel();
        heightField = new javax.swing.JTextField();
        weightLabel = new javax.swing.JLabel();
        weightField = new javax.swing.JTextField();
        editButton = new javax.swing.JButton();
        passwordButton = new javax.swing.JButton();
        accountPanelBackground = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        mainPanel.setBackground(new java.awt.Color(250, 245, 241));
        mainPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        sidePanel.setBackground(new java.awt.Color(57, 69, 46));
        sidePanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        logoLabel.setText("<html><center>Smart<br>Coaching</center></html>");
        logoLabel.setFont(new java.awt.Font("Serif", 1, 28)); // NOI18N
        logoLabel.setForeground(new java.awt.Color(255, 255, 255));
        logoLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        sidePanel.add(logoLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 25, 175, 80));
        sidePanel.add(separator, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 115, 155, 2));

        accountLabel.setText("My Account");
        accountLabel.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
        accountLabel.setForeground(new java.awt.Color(255, 255, 255));
        accountLabel.setBackground(new java.awt.Color(101, 116, 81));
        accountLabel.setOpaque(true);
        accountLabel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/account.png"))); // NOI18N
        sidePanel.add(accountLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 140, 175, 45));

        searchButton.setText("Search Plans");
        searchButton.setFont(new java.awt.Font("SansSerif", 0, 16)); // NOI18N
        searchButton.setForeground(new java.awt.Color(255, 255, 255));
        searchButton.setBackground(new java.awt.Color(57, 69, 46));
        searchButton.setFocusPainted(false);
        searchButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/search.png"))); // NOI18N
        searchButton.setBorderPainted(false);
        searchButton.setContentAreaFilled(false);
        searchButton.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        searchButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                searchButtonActionPerformed(evt);
            }
        });
        sidePanel.add(searchButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 200, 175, 45));

        purchasesButton.setText("Purchases");
        purchasesButton.setFont(new java.awt.Font("SansSerif", 0, 16)); // NOI18N
        purchasesButton.setForeground(new java.awt.Color(255, 255, 255));
        purchasesButton.setBackground(new java.awt.Color(57, 69, 46));
        purchasesButton.setFocusPainted(false);
        purchasesButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/bag.png"))); // NOI18N
        purchasesButton.setBorderPainted(false);
        purchasesButton.setContentAreaFilled(false);
        purchasesButton.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        purchasesButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                purchasesButtonActionPerformed(evt);
            }
        });
        sidePanel.add(purchasesButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 260, 175, 45));

        logoutButton.setText("Log out");
        logoutButton.setFont(new java.awt.Font("SansSerif", 0, 16)); // NOI18N
        logoutButton.setForeground(new java.awt.Color(255, 255, 255));
        logoutButton.setBackground(new java.awt.Color(57, 69, 46));
        logoutButton.setFocusPainted(false);
        logoutButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/logout.png"))); // NOI18N
        logoutButton.setBorderPainted(false);
        logoutButton.setContentAreaFilled(false);
        logoutButton.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        logoutButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                logoutButtonActionPerformed(evt);
            }
        });
        sidePanel.add(logoutButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 540, 175, 45));

        helpButton.setText("Help");
        helpButton.setFont(new java.awt.Font("SansSerif", 0, 16)); // NOI18N
        helpButton.setForeground(new java.awt.Color(255, 255, 255));
        helpButton.setBackground(new java.awt.Color(57, 69, 46));
        helpButton.setFocusPainted(false);
        helpButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/help.png"))); // NOI18N
        helpButton.setBorderPainted(false);
        helpButton.setContentAreaFilled(false);
        helpButton.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        helpButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                helpButtonActionPerformed(evt);
            }
        });
        sidePanel.add(helpButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 320, 175, 45));

        mainPanel.add(sidePanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 195, 650));

        welcome.setText("Hello, Trainee!");
        welcome.setFont(new java.awt.Font("Serif", 1, 30)); // NOI18N
        welcome.setForeground(new java.awt.Color(57, 69, 46));
        mainPanel.add(welcome, new org.netbeans.lib.awtextra.AbsoluteConstraints(225, 25, 550, 45));

        subtitle.setText("Welcome to Smart Coaching");
        subtitle.setForeground(new java.awt.Color(128, 128, 128));
        mainPanel.add(subtitle, new org.netbeans.lib.awtextra.AbsoluteConstraints(225, 70, 550, 25));

        accountPanel.setBackground(new java.awt.Color(255, 255, 255));
        accountPanel.setOpaque(false);
        accountPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        titleLabel.setText("Personal Information");
        titleLabel.setFont(new java.awt.Font("Serif", 1, 25)); // NOI18N
        titleLabel.setForeground(new java.awt.Color(57, 69, 46));
        titleLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        accountPanel.add(titleLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 40, 525, 50));

        nameLabel.setText("Full Name");
        nameLabel.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        nameLabel.setForeground(new java.awt.Color(101, 116, 81));
        accountPanel.add(nameLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(25, 120, 245, 20));

        nameField.setEditable(false);
        nameField.setBackground(new java.awt.Color(245, 243, 238));
        nameField.setForeground(new java.awt.Color(57, 69, 46));
        nameField.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        accountPanel.add(nameField, new org.netbeans.lib.awtextra.AbsoluteConstraints(25, 145, 245, 35));

        emailLabel.setText("Email");
        emailLabel.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        emailLabel.setForeground(new java.awt.Color(101, 116, 81));
        accountPanel.add(emailLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 120, 245, 20));

        emailField.setEditable(false);
        emailField.setBackground(new java.awt.Color(245, 243, 238));
        emailField.setForeground(new java.awt.Color(57, 69, 46));
        emailField.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        accountPanel.add(emailField, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 145, 245, 35));

        birthLabel.setText("Date of Birth");
        birthLabel.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        birthLabel.setForeground(new java.awt.Color(101, 116, 81));
        accountPanel.add(birthLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(25, 200, 245, 20));

        birthField.setEditable(false);
        birthField.setBackground(new java.awt.Color(245, 243, 238));
        birthField.setForeground(new java.awt.Color(57, 69, 46));
        birthField.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        accountPanel.add(birthField, new org.netbeans.lib.awtextra.AbsoluteConstraints(25, 225, 245, 35));

        genderLabel.setText("Gender");
        genderLabel.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        genderLabel.setForeground(new java.awt.Color(101, 116, 81));
        accountPanel.add(genderLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 200, 245, 20));

        genderField.setEditable(false);
        genderField.setBackground(new java.awt.Color(245, 243, 238));
        genderField.setForeground(new java.awt.Color(57, 69, 46));
        genderField.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        accountPanel.add(genderField, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 225, 245, 35));

        heightLabel.setText("Height (cm)");
        heightLabel.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        heightLabel.setForeground(new java.awt.Color(101, 116, 81));
        accountPanel.add(heightLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(25, 280, 245, 20));

        heightField.setEditable(false);
        heightField.setBackground(new java.awt.Color(245, 243, 238));
        heightField.setForeground(new java.awt.Color(57, 69, 46));
        heightField.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        accountPanel.add(heightField, new org.netbeans.lib.awtextra.AbsoluteConstraints(25, 305, 245, 35));

        weightLabel.setText("Weight (kg)");
        weightLabel.setFont(new java.awt.Font("SansSerif", 1, 13)); // NOI18N
        weightLabel.setForeground(new java.awt.Color(101, 116, 81));
        accountPanel.add(weightLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 280, 245, 20));

        weightField.setEditable(false);
        weightField.setBackground(new java.awt.Color(245, 243, 238));
        weightField.setForeground(new java.awt.Color(57, 69, 46));
        weightField.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        accountPanel.add(weightField, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 305, 245, 35));

        editButton.setText("Edit Profile");
        editButton.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        editButton.setBackground(new java.awt.Color(101, 116, 81));
        editButton.setForeground(new java.awt.Color(255, 255, 255));
        editButton.setBorderPainted(false);
        editButton.setFocusPainted(false);
        editButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/edit.png"))); // NOI18N
        editButton.setOpaque(true);
        editButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                editButtonActionPerformed(evt);
            }
        });
        accountPanel.add(editButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(25, 400, 245, 40));

        passwordButton.setText("Change Password");
        passwordButton.setFont(new java.awt.Font("SansSerif", 1, 15)); // NOI18N
        passwordButton.setBackground(new java.awt.Color(225, 231, 215));
        passwordButton.setForeground(new java.awt.Color(57, 69, 46));
        passwordButton.setBorderPainted(false);
        passwordButton.setFocusPainted(false);
        passwordButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/greenLock.png"))); // NOI18N
        passwordButton.setOpaque(true);
        passwordButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                passwordButtonActionPerformed(evt);
            }
        });
        accountPanel.add(passwordButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 400, 245, 40));

        accountPanelBackground.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/accountBg.png"))); // NOI18N
        accountPanel.add(accountPanelBackground, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 565, 470));

        mainPanel.add(accountPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 115, 565, 470));

        getContentPane().add(mainPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 820, 650));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void searchButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchButtonActionPerformed
        new TraineeSearchPlans(traineeId).setVisible(true);
        dispose();
    }//GEN-LAST:event_searchButtonActionPerformed

    private void purchasesButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_purchasesButtonActionPerformed
        new TraineePurchases(traineeId).setVisible(true);
        dispose();
    }//GEN-LAST:event_purchasesButtonActionPerformed

    private void logoutButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_logoutButtonActionPerformed
        new WelcomeFrame().setVisible(true);
        dispose();
    }//GEN-LAST:event_logoutButtonActionPerformed

    private void editButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_editButtonActionPerformed
        editProfile();
    }//GEN-LAST:event_editButtonActionPerformed

    private void passwordButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_passwordButtonActionPerformed
        changePassword();
    }//GEN-LAST:event_passwordButtonActionPerformed

    private void loadTraineeData() {
        editButton.setEnabled(false);
        passwordButton.setEnabled(false);
        new SwingWorker<String[], Void>() {
            protected String[] doInBackground() throws Exception {
                String sql = "SELECT name,email,\"birthDate\",gender,height,weight FROM public.\"Trainee\" WHERE trainee_id=?";
                try (Connection con=DBConnection.getConnection(); PreparedStatement ps=con.prepareStatement(sql)) {
                    ps.setInt(1,traineeId);
                    try(ResultSet rs=ps.executeQuery()) {
                        if(rs.next()) return new String[]{rs.getString(1),rs.getString(2),rs.getString(3),rs.getString(4),rs.getString(5),rs.getString(6)};
                    }
                }
                return null;
            }
            protected void done() {
                if (!isDisplayable()) return;
                try {
                    String[] data=get();
                    if(data==null) return;
                    nameField.setText(data[0]); welcome.setText("Hello, "+data[0]+"!");
                    emailField.setText(data[1]); birthField.setText(data[2]); genderField.setText(data[3]);
                    heightField.setText(data[4]==null?"Not provided":data[4]); weightField.setText(data[5]==null?"Not provided":data[5]);
                    editButton.setEnabled(true); passwordButton.setEnabled(true);
                } catch(Exception e) { JOptionPane.showMessageDialog(TraineeAccount.this,"Error loading account information."); }
            }
        }.execute();
    }

    private void editProfile() {
        if (traineeId <= 0) return;
        JTextField name = new JTextField(nameField.getText());
        JTextField height = new JTextField(heightField.getText().equals("Not provided") ? "" : heightField.getText());
        JTextField weight = new JTextField(weightField.getText().equals("Not provided") ? "" : weightField.getText());
        Object[] fields = {"Full Name", name, "Height (cm) - Optional", height, "Weight (kg) - Optional", weight};
        if (JOptionPane.showConfirmDialog(this, fields, "Edit Profile", JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION) return;
        if (name.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Name cannot be empty.");
            return;
        }
        try {
            Float h = height.getText().trim().isEmpty() ? null : Float.parseFloat(height.getText().trim());
            Integer w = weight.getText().trim().isEmpty() ? null : Integer.parseInt(weight.getText().trim());
            if ((h != null && (!Float.isFinite(h) || h <= 0)) || (w != null && w <= 0)) {
                JOptionPane.showMessageDialog(this, "Please enter valid positive numbers.");
                return;
            }
            String sql = "UPDATE public.\"Trainee\" SET name = ?, height = ?, weight = ? WHERE trainee_id = ?";
            try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, name.getText().trim());
                ps.setObject(2, h, Types.REAL);
                ps.setObject(3, w, Types.INTEGER);
                ps.setInt(4, traineeId);
                if (ps.executeUpdate() == 1) {
                    loadTraineeData();
                    JOptionPane.showMessageDialog(this, "Profile updated successfully!");
                } else JOptionPane.showMessageDialog(this, "Profile could not be updated.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error updating profile.");
        }
    }

    private void changePassword() {
        if (traineeId <= 0) return;
        JPasswordField current = new JPasswordField();
        JPasswordField password = new JPasswordField();
        JPasswordField confirm = new JPasswordField();
        Object[] fields = {"Current Password", current, "New Password", password, "Confirm New Password", confirm};
        if (JOptionPane.showConfirmDialog(this, fields, "Change Password", JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION) return;
        String oldPass = new String(current.getPassword());
        String newPass = new String(password.getPassword());
        if (oldPass.isEmpty() || newPass.isEmpty() || confirm.getPassword().length == 0) {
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
            try (PreparedStatement ps = con.prepareStatement("SELECT password FROM public.\"Trainee\" WHERE trainee_id = ?")) {
                ps.setInt(1, traineeId);
                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next()) return;
                    oldHash = rs.getString("password");
                }
            }
            if (!PasswordUtil.verify(oldPass, oldHash)) {
                JOptionPane.showMessageDialog(this, "Current password is incorrect.");
                return;
            }
            try (PreparedStatement ps = con.prepareStatement("UPDATE public.\"Trainee\" SET password = ? WHERE trainee_id = ? AND password = ?")) {
                ps.setString(1, PasswordUtil.hash(newPass));
                ps.setInt(2, traineeId);
                ps.setString(3, oldHash);
                JOptionPane.showMessageDialog(this, ps.executeUpdate() == 1 ? "Password changed successfully!" : "Password could not be updated.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error changing password.");
        }
    }

private void helpButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_helpButtonActionPerformed
    new TraineeHelp(traineeId).setVisible(true);
    dispose();
}//GEN-LAST:event_helpButtonActionPerformed
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel accountLabel;
    private javax.swing.JPanel accountPanel;
    private javax.swing.JLabel accountPanelBackground;
    private javax.swing.JTextField birthField;
    private javax.swing.JLabel birthLabel;
    private javax.swing.JButton editButton;
    private javax.swing.JTextField emailField;
    private javax.swing.JLabel emailLabel;
    private javax.swing.JTextField genderField;
    private javax.swing.JLabel genderLabel;
    private javax.swing.JTextField heightField;
    private javax.swing.JLabel heightLabel;
    private javax.swing.JButton helpButton;
    private javax.swing.JLabel logoLabel;
    private javax.swing.JButton logoutButton;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JTextField nameField;
    private javax.swing.JLabel nameLabel;
    private javax.swing.JButton passwordButton;
    private javax.swing.JButton purchasesButton;
    private javax.swing.JButton searchButton;
    private javax.swing.JSeparator separator;
    private javax.swing.JPanel sidePanel;
    private javax.swing.JLabel subtitle;
    private javax.swing.JLabel titleLabel;
    private javax.swing.JTextField weightField;
    private javax.swing.JLabel weightLabel;
    private javax.swing.JLabel welcome;
    // End of variables declaration//GEN-END:variables
}
