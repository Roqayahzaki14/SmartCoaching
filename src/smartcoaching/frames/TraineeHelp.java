package smartcoaching.frames;
import javax.swing.*;
import java.awt.*;
import java.sql.*;
import smartcoaching.DBConnection;

public class TraineeHelp extends JFrame {
private int traineeId;
public TraineeHelp() { initComponents();
        accountButton.setBorderPainted(false); accountButton.setContentAreaFilled(false); accountButton.setOpaque(false); accountButton.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        searchButton.setBorderPainted(false); searchButton.setContentAreaFilled(false); searchButton.setOpaque(false); searchButton.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        logoutButton.setBorderPainted(false); logoutButton.setContentAreaFilled(false); logoutButton.setOpaque(false); logoutButton.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        
        purchasesButton.setBorderPainted(false); purchasesButton.setContentAreaFilled(false); purchasesButton.setOpaque(false); purchasesButton.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        
        
         setLocationRelativeTo(null); }
public TraineeHelp(int traineeId) { this(); this.traineeId=traineeId; }
public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new TraineeHelp(1).setVisible(true));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainPanel = new javax.swing.JPanel();
        sidePanel = new javax.swing.JPanel();
        logo = new javax.swing.JLabel();
        separator = new javax.swing.JSeparator();
        accountButton = new javax.swing.JButton();
        searchButton = new javax.swing.JButton();
        logoutButton = new javax.swing.JButton();
        selectedLabel = new javax.swing.JLabel();
        purchasesButton = new javax.swing.JButton();
        titleLabel = new javax.swing.JLabel();
        subtitleLabel = new javax.swing.JLabel();
        contactPanel = new javax.swing.JPanel();
        contactTitle = new javax.swing.JLabel();
        emailTitle = new javax.swing.JLabel();
        emailLabel = new javax.swing.JLabel();
        phoneTitle = new javax.swing.JLabel();
        phoneLabel = new javax.swing.JLabel();
        contactSeparator = new javax.swing.JSeparator();
        emailIcon = new javax.swing.JLabel();
        phoneIcon = new javax.swing.JLabel();
        contactPanelBackground = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);
        setTitle("Smart Coaching - Help");
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        mainPanel.setBackground(new java.awt.Color(250, 245, 241));
        mainPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        sidePanel.setBackground(new java.awt.Color(57, 69, 46));
        sidePanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        logo.setText("<html><center>Smart<br>Coaching</center></html>");
        logo.setForeground(new java.awt.Color(255, 255, 255));
        logo.setFont(new java.awt.Font("Serif", 1, 28)); // NOI18N
        logo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        sidePanel.add(logo, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 25, 175, 80));
        sidePanel.add(separator, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 115, 155, 2));

        accountButton.setBackground(new java.awt.Color(57, 69, 46));
        accountButton.setFont(new java.awt.Font("SansSerif", 0, 16)); // NOI18N
        accountButton.setForeground(new java.awt.Color(255, 255, 255));
        accountButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/account.png"))); // NOI18N
        accountButton.setText("My Account");
        accountButton.setBorderPainted(false);
        accountButton.setContentAreaFilled(false);
        accountButton.setFocusPainted(false);
        accountButton.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        accountButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                accountButtonActionPerformed(evt);
            }
        });
        sidePanel.add(accountButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 140, 175, 45));

        searchButton.setBackground(new java.awt.Color(57, 69, 46));
        searchButton.setFont(new java.awt.Font("SansSerif", 0, 16)); // NOI18N
        searchButton.setForeground(new java.awt.Color(255, 255, 255));
        searchButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/search.png"))); // NOI18N
        searchButton.setText("Search Plans");
        searchButton.setBorderPainted(false);
        searchButton.setContentAreaFilled(false);
        searchButton.setFocusPainted(false);
        searchButton.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        searchButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                searchButtonActionPerformed(evt);
            }
        });
        sidePanel.add(searchButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 200, 175, 45));

        logoutButton.setText("Log out");
        logoutButton.setBackground(new java.awt.Color(57, 69, 46));
        logoutButton.setForeground(new java.awt.Color(255, 255, 255));
        logoutButton.setFont(new java.awt.Font("SansSerif", 0, 16)); // NOI18N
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

        selectedLabel.setBackground(new java.awt.Color(101, 116, 81));
        selectedLabel.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
        selectedLabel.setForeground(new java.awt.Color(255, 255, 255));
        selectedLabel.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        selectedLabel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/help.png"))); // NOI18N
        selectedLabel.setText("Help");
        selectedLabel.setOpaque(true);
        sidePanel.add(selectedLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 320, 175, 45));

        purchasesButton.setBackground(new java.awt.Color(57, 69, 46));
        purchasesButton.setFont(new java.awt.Font("SansSerif", 0, 16)); // NOI18N
        purchasesButton.setForeground(new java.awt.Color(255, 255, 255));
        purchasesButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/bag.png"))); // NOI18N
        purchasesButton.setText("Purchases");
        purchasesButton.setBorderPainted(false);
        purchasesButton.setContentAreaFilled(false);
        purchasesButton.setFocusPainted(false);
        purchasesButton.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        purchasesButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                purchasesButtonActionPerformed(evt);
            }
        });
        sidePanel.add(purchasesButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 260, 175, 45));

        mainPanel.add(sidePanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 195, 650));

        titleLabel.setText("Help & Support");
        titleLabel.setForeground(new java.awt.Color(57, 69, 46));
        titleLabel.setFont(new java.awt.Font("SansSerif", 1, 40)); // NOI18N
        mainPanel.add(titleLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(225, 25, 565, 55));

        subtitleLabel.setText("We are here to help you.");
        subtitleLabel.setForeground(new java.awt.Color(128, 128, 128));
        subtitleLabel.setFont(new java.awt.Font("SansSerif", 0, 19)); // NOI18N
        mainPanel.add(subtitleLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(225, 82, 550, 30));

        contactPanel.setBackground(new java.awt.Color(255, 255, 255));
        contactPanel.setOpaque(false);
        contactPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        contactTitle.setText("Contact Us");
        contactTitle.setForeground(new java.awt.Color(57, 69, 46));
        contactTitle.setFont(new java.awt.Font("SansSerif", 1, 32)); // NOI18N
        contactPanel.add(contactTitle, new org.netbeans.lib.awtextra.AbsoluteConstraints(35, 25, 490, 45));

        emailTitle.setText("Email");
        emailTitle.setForeground(new java.awt.Color(57, 69, 46));
        emailTitle.setFont(new java.awt.Font("SansSerif", 1, 23)); // NOI18N
        contactPanel.add(emailTitle, new org.netbeans.lib.awtextra.AbsoluteConstraints(125, 98, 390, 30));

        emailLabel.setText("support@gmail.com");
        emailLabel.setForeground(new java.awt.Color(128, 128, 128));
        emailLabel.setFont(new java.awt.Font("SansSerif", 0, 22)); // NOI18N
        contactPanel.add(emailLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(125, 132, 390, 35));

        phoneTitle.setText("Phone");
        phoneTitle.setForeground(new java.awt.Color(57, 69, 46));
        phoneTitle.setFont(new java.awt.Font("SansSerif", 1, 23)); // NOI18N
        contactPanel.add(phoneTitle, new org.netbeans.lib.awtextra.AbsoluteConstraints(125, 230, 390, 30));

        phoneLabel.setText("0513627800");
        phoneLabel.setForeground(new java.awt.Color(128, 128, 128));
        phoneLabel.setFont(new java.awt.Font("SansSerif", 0, 22)); // NOI18N
        contactPanel.add(phoneLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(125, 264, 390, 35));
        contactPanel.add(contactSeparator, new org.netbeans.lib.awtextra.AbsoluteConstraints(35, 195, 495, 2));

        emailIcon.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        emailIcon.setBackground(new java.awt.Color(233, 237, 228));
        emailIcon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/email.png"))); // NOI18N
        contactPanel.add(emailIcon, new org.netbeans.lib.awtextra.AbsoluteConstraints(35, 98, 66, 66));

        phoneIcon.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        phoneIcon.setBackground(new java.awt.Color(233, 237, 228));
        phoneIcon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/phone.png"))); // NOI18N
        contactPanel.add(phoneIcon, new org.netbeans.lib.awtextra.AbsoluteConstraints(35, 230, 66, 66));

        contactPanelBackground.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/contactBg.png"))); // NOI18N
        contactPanel.add(contactPanelBackground, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 565, 380));

        mainPanel.add(contactPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(225, 170, 565, 380));

        getContentPane().add(mainPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 820, 650));

        pack();
    }// </editor-fold>//GEN-END:initComponents
private void accountButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_accountButtonActionPerformed
    new TraineeAccount(traineeId).setVisible(true); dispose();
}//GEN-LAST:event_accountButtonActionPerformed
private void searchButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchButtonActionPerformed
    new TraineeSearchPlans(traineeId).setVisible(true); dispose();
}//GEN-LAST:event_searchButtonActionPerformed
private void logoutButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_logoutButtonActionPerformed
    new loginFrame().setVisible(true); dispose();
}//GEN-LAST:event_logoutButtonActionPerformed
private void purchasesButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_purchasesButtonActionPerformed
    new TraineePurchases(traineeId).setVisible(true);
    dispose();
}//GEN-LAST:event_purchasesButtonActionPerformed
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton accountButton;
    private javax.swing.JPanel contactPanel;
    private javax.swing.JLabel contactPanelBackground;
    private javax.swing.JSeparator contactSeparator;
    private javax.swing.JLabel contactTitle;
    private javax.swing.JLabel emailIcon;
    private javax.swing.JLabel emailLabel;
    private javax.swing.JLabel emailTitle;
    private javax.swing.JLabel logo;
    private javax.swing.JButton logoutButton;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JLabel phoneIcon;
    private javax.swing.JLabel phoneLabel;
    private javax.swing.JLabel phoneTitle;
    private javax.swing.JButton purchasesButton;
    private javax.swing.JButton searchButton;
    private javax.swing.JLabel selectedLabel;
    private javax.swing.JSeparator separator;
    private javax.swing.JPanel sidePanel;
    private javax.swing.JLabel subtitleLabel;
    private javax.swing.JLabel titleLabel;
    // End of variables declaration//GEN-END:variables
}
