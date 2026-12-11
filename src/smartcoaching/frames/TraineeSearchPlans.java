package smartcoaching.frames;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import smartcoaching.DBConnection;
import smartcoaching.logic.HintText;
import smartcoaching.logic.Payment;

public class TraineeSearchPlans extends JFrame {

    private int traineeId;
    private boolean ready;
    private final JPanel plansPanel = new JPanel();

    public TraineeSearchPlans() {
        initComponents();
        accountButton.setBorderPainted(false);
        accountButton.setContentAreaFilled(false);
        accountButton.setOpaque(false);
        accountButton.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        purchasesButton.setBorderPainted(false);
        purchasesButton.setContentAreaFilled(false);
        purchasesButton.setOpaque(false);
        purchasesButton.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        logoutButton.setBorderPainted(false);
        logoutButton.setContentAreaFilled(false);
        logoutButton.setOpaque(false);
        logoutButton.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);

        helpButton.setBorderPainted(false);
        helpButton.setContentAreaFilled(false);
        helpButton.setOpaque(false);
        helpButton.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        searchButton.setBorderPainted(false);
        searchButton.setContentAreaFilled(true);
        searchButton.setOpaque(true);
        resetButton.setBorderPainted(false);
        resetButton.setContentAreaFilled(true);
        resetButton.setOpaque(true);
        getContentPane().setPreferredSize(new Dimension(820, 650));
        pack();
        setLocationRelativeTo(null);
        plansPanel.setLayout(new BoxLayout(plansPanel, BoxLayout.Y_AXIS));
        plansPanel.setBackground(new Color(250, 245, 241));
        scroll.setViewportView(plansPanel);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        HintText.install(searchField, "Search by plan or coach...");
    }
    private final java.util.List<String[]> plans = new java.util.ArrayList<>();

    public TraineeSearchPlans(int traineeId) {
        this();
        this.traineeId = traineeId;
        loadCatalog();
    }

    private void loadCatalog() {
        plansPanel.add(new JLabel("Loading plans..."));
        new SwingWorker<java.util.List<String[]>, Void>() {
            protected java.util.List<String[]> doInBackground() throws Exception {
                java.util.List<String[]> rows = new java.util.ArrayList<>();
                String sql = "SELECT p.plan_id,p.plan_name,c.full_name,p.description,p.price FROM public.\"Workout_Plan\" p JOIN public.\"Coach\" c ON p.coach_id=c.coach_id WHERE p.status='published' ORDER BY p.plan_id";
                try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        rows.add(new String[]{rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5)});
                    }
                }
                return rows;
            }

            protected void done() {
                if (!isDisplayable()) {
                    return;
                }
                try {
                    plans.addAll(get());
                    java.util.Set<String> coaches = new java.util.TreeSet<>();
                    for (String[] row : plans) {
                        coaches.add(row[2]);
                    }
                    for (String coach : coaches) {
                        coachFilter.addItem(coach);
                    }
                    ready = true;
                    loadPlans();
                } catch (Exception e) {
                    plansPanel.removeAll();
                    plansPanel.add(new JLabel("Error loading workout plans."));
                    plansPanel.revalidate();
                    plansPanel.repaint();
                }
            }
        }.execute();
    }

    private void loadPlans() {
        plansPanel.removeAll();
        String keyword = HintText.value(searchField).toLowerCase(java.util.Locale.ROOT);
        String coach = (String) coachFilter.getSelectedItem();
        java.util.List<String[]> filtered = new java.util.ArrayList<>();
        for (String[] row : plans) {
            if ((row[1].toLowerCase(java.util.Locale.ROOT).contains(keyword) || row[2].toLowerCase(java.util.Locale.ROOT).contains(keyword)) && (coach == null || coach.equals("All coaches") || coach.equals(row[2]))) {
                filtered.add(row);
            }
        }
        if ("Lowest price".equals(priceFilter.getSelectedItem())) {
            filtered.sort((a, b) -> new java.math.BigDecimal(a[4]).compareTo(new java.math.BigDecimal(b[4])));
        }
        if ("Highest price".equals(priceFilter.getSelectedItem())) {
            filtered.sort((a, b) -> new java.math.BigDecimal(b[4]).compareTo(new java.math.BigDecimal(a[4])));
        }
        for (String[] row : filtered) {
            addPlanCard(Long.parseLong(row[0]), row[1], row[2], row[3], row[4]);
        }
        if (filtered.isEmpty()) {
            plansPanel.add(new JLabel("No plans available yet."));
        }
        plansPanel.revalidate();
        plansPanel.repaint();
    }

    private void addPlanCard(long id, String name, String coach, String description, String price) {
        Color darkGreen = new Color(57, 69, 46);
        Color green = new Color(101, 116, 81);
        JPanel card = new JPanel(new BorderLayout(8, 8));
        card.setBackground(Color.WHITE);

        card.setBorder(BorderFactory.createEmptyBorder(12, 18, 12, 18));
        card.setMaximumSize(new Dimension(Short.MAX_VALUE, 130));
        card.setPreferredSize(new Dimension(530, 130));
        JLabel title = new JLabel(name);
        title.setFont(new Font("Serif", Font.BOLD, 23));
        title.setForeground(darkGreen);
        card.add(title, BorderLayout.NORTH);
        JLabel coachLabel = new JLabel("Coach: " + coach);
        coachLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));
        coachLabel.setForeground(Color.GRAY);
        card.add(coachLabel, BorderLayout.CENTER);
        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setOpaque(false);
        String displayPrice = new java.math.BigDecimal(price).stripTrailingZeros().toPlainString();
        JLabel amount = new JLabel(displayPrice + " SAR");
        amount.setFont(new Font("SansSerif", Font.BOLD, 19));
        amount.setForeground(green);
        bottom.add(amount, BorderLayout.WEST);
        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        actions.setOpaque(false);
        JButton details = new JButton("View Details");
        JButton buy = new JButton("Buy Plan");
        details.setPreferredSize(new Dimension(120, 34));
        buy.setPreferredSize(new Dimension(120, 34));
        details.setBackground(new Color(235, 239, 229));
        details.setForeground(darkGreen);
        buy.setBackground(green);
        buy.setForeground(Color.WHITE);
        for (JButton button : new JButton[]{details, buy}) {
            button.setFont(new Font("SansSerif", Font.BOLD, 13));
            button.setOpaque(true);
            button.setContentAreaFilled(true);
            button.setBorderPainted(false);
            new smartcoaching.logic.RoundedButtons(button, button.getBackground());
            button.setBorderPainted(false);
            button.setFocusPainted(false);
        }
        actions.add(details);
        actions.add(buy);
        bottom.add(actions, BorderLayout.EAST);
        card.add(bottom, BorderLayout.SOUTH);
        details.addActionListener(e -> JOptionPane.showMessageDialog(this, name
                + "\n\nCoach: " + coach + "\n\n" + (description == null ? "No description" : description) + "\n\nPrice: " + price
                + " SAR", "Plan Details", JOptionPane.PLAIN_MESSAGE));
        buy.addActionListener(e -> buyPlan(id, name, price));
        plansPanel.add(card);
        plansPanel.add(Box.createVerticalStrut(12));
    }

    private boolean showCheckout(String name, String price) {
        JDialog dialog = new JDialog(this, "Checkout", true);
        JPanel panel = new JPanel(new GridLayout(0, 1, 0, 8));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(24, 28, 24, 28));
        JLabel title = new JLabel("Order Summary");
        title.setFont(new Font("Serif", Font.BOLD, 28));
        title.setForeground(new Color(57, 69, 46));
        panel.add(title);
        JLabel plan = new JLabel(name, new ImageIcon(getClass().getResource("/images/fitness.png")), SwingConstants.LEFT);
        plan.setIconTextGap(14);
        plan.setFont(new Font("SansSerif", Font.BOLD, 20));
        panel.add(plan);
        JPanel total = new JPanel(new BorderLayout());
        total.setBackground(new Color(235, 239, 229));

        total.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));
        total.add(new JLabel("Total"), BorderLayout.WEST);
        JLabel amount = new JLabel(new java.math.BigDecimal(price).stripTrailingZeros().toPlainString() + " SAR");
        amount.setFont(new Font("SansSerif", Font.BOLD, 22));
        amount.setForeground(new Color(57, 69, 46));
        total.add(amount, BorderLayout.EAST);
        panel.add(total);
        panel.add(new JLabel("Payment Method"));
        panel.add(new JLabel("PayPal ", new ImageIcon(getClass().getResource("/images/payment.png")), SwingConstants.LEFT));
        JPanel actions = new JPanel(new GridLayout(1, 2, 10, 0));
        actions.setOpaque(false);
        JButton confirm = new JButton("Continue to PayPal");
        JButton cancel = new JButton("Cancel");
        confirm.setBackground(new Color(101, 116, 81));
        confirm.setForeground(Color.WHITE);
        cancel.setBackground(new Color(235, 239, 229));
        new smartcoaching.logic.RoundedButtons(confirm, confirm.getBackground());
        confirm.setBorderPainted(false);
        new smartcoaching.logic.RoundedButtons(cancel, cancel.getBackground());
        cancel.setBorderPainted(false);
        boolean[] accepted = {false};
        confirm.addActionListener(e -> {
            accepted[0] = true;
            dialog.dispose();
        });
        cancel.addActionListener(e -> dialog.dispose());
        actions.add(confirm);
        actions.add(cancel);
        panel.add(actions);
        dialog.setContentPane(panel);
        dialog.setSize(420, 400);
        dialog.setLocationRelativeTo(this);
        dialog.setResizable(false);
        dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        dialog.setVisible(true);
        return accepted[0];
    }

 private void buyPlan(long id, String name, String price) {
   String[] options = {"PayPal", "Cancel"};
    int action = JOptionPane.showOptionDialog(
            this, "Select payment mode.", "Payment",
            JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE,
            null, options, options[1]);

  
    if (action != 0 || !showCheckout(name, price)) {
        return;
    }

    Payment payment = new Payment();
    try {
        if (!payment.saveTestPurchase(traineeId, id)) {
            JOptionPane.showMessageDialog(this, "Plan already purchased or unavailable.");
            return;
        }
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Unable to save practice purchase.");
        return;
    }

    new TraineePurchases(traineeId).setVisible(true);
    dispose();

    try {
        payment.openPayPal();
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null,
                "Practice purchase saved, but PayPal could not open.");
    }
}
    private void savePracticePurchase(long id) {
        int choice = JOptionPane.showConfirmDialog(this,
                "Save a practice purchase? No real charges.",
                "Practice Purchase", JOptionPane.YES_NO_OPTION);
        if (choice != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            Payment payment = new Payment();
            if (payment.saveTestPurchase(traineeId, id)) {
                new TraineePurchases(traineeId).setVisible(true);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Plan already purchased or unavailable.");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Unable to save practice purchase.");
        }
    }

    @SuppressWarnings("unchecked")
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new TraineeSearchPlans(1).setVisible(true));
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainPanel = new javax.swing.JPanel();
        sidePanel = new javax.swing.JPanel();
        logo = new javax.swing.JLabel();
        separator = new javax.swing.JSeparator();
        accountButton = new javax.swing.JButton();
        purchasesButton = new javax.swing.JButton();
        logoutButton = new javax.swing.JButton();
        selectedLabel = new javax.swing.JLabel();
        helpButton = new javax.swing.JButton();
        titleLabel = new javax.swing.JLabel();
        subtitleLabel = new javax.swing.JLabel();
        searchField = new javax.swing.JTextField();
        searchButton = new javax.swing.JButton();
        priceFilter = new javax.swing.JComboBox();
        coachFilter = new javax.swing.JComboBox();
        resetButton = new javax.swing.JButton();
        scroll = new javax.swing.JScrollPane();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Smart Coaching - Search Plans");
        setResizable(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        mainPanel.setBackground(new java.awt.Color(250, 245, 241));
        mainPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        sidePanel.setBackground(new java.awt.Color(57, 69, 46));
        sidePanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        logo.setFont(new java.awt.Font("Serif", 1, 28)); // NOI18N
        logo.setForeground(new java.awt.Color(255, 255, 255));
        logo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        logo.setText("<html><center>Smart<br>Coaching</center></html>");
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

        logoutButton.setBackground(new java.awt.Color(57, 69, 46));
        logoutButton.setFont(new java.awt.Font("SansSerif", 0, 16)); // NOI18N
        logoutButton.setForeground(new java.awt.Color(255, 255, 255));
        logoutButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/logout.png"))); // NOI18N
        logoutButton.setText("Log out");
        logoutButton.setBorderPainted(false);
        logoutButton.setContentAreaFilled(false);
        logoutButton.setFocusPainted(false);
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
        selectedLabel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/search.png"))); // NOI18N
        selectedLabel.setText("Search Plans");
        selectedLabel.setOpaque(true);
        sidePanel.add(selectedLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 200, 175, 45));

        helpButton.setText("Help");
        helpButton.setBackground(new java.awt.Color(57, 69, 46));
        helpButton.setForeground(new java.awt.Color(255, 255, 255));
        helpButton.setFont(new java.awt.Font("SansSerif", 0, 16)); // NOI18N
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

        titleLabel.setText("Explore Workout Plans");
        titleLabel.setForeground(new java.awt.Color(57, 69, 46));
        titleLabel.setFont(new java.awt.Font("Serif", 1, 30)); // NOI18N
        mainPanel.add(titleLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(225, 25, 550, 45));

        subtitleLabel.setText("Find the right plan for you.");
        subtitleLabel.setForeground(new java.awt.Color(128, 128, 128));
        mainPanel.add(subtitleLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(225, 70, 550, 25));

        searchField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                searchFieldActionPerformed(evt);
            }
        });
        mainPanel.add(searchField, new org.netbeans.lib.awtextra.AbsoluteConstraints(225, 115, 420, 40));

        searchButton.setText("Search");
        searchButton.setBackground(new java.awt.Color(101, 116, 81));
        searchButton.setForeground(new java.awt.Color(255, 255, 255));
        searchButton.setFocusPainted(false);
        searchButton.setBorderPainted(false);
        searchButton.setOpaque(true);
        searchButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                searchButtonActionPerformed(evt);
            }
        });
        mainPanel.add(searchButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(655, 115, 125, 40));

        priceFilter.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "All prices", "Lowest price", "Highest price" }));
        priceFilter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                priceFilterActionPerformed(evt);
            }
        });
        mainPanel.add(priceFilter, new org.netbeans.lib.awtextra.AbsoluteConstraints(225, 170, 245, 35));

        coachFilter.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "All coaches" }));
        coachFilter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                coachFilterActionPerformed(evt);
            }
        });
        mainPanel.add(coachFilter, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 170, 245, 35));

        resetButton.setBackground(new java.awt.Color(101, 116, 81));
        resetButton.setForeground(new java.awt.Color(255, 255, 255));
        resetButton.setFocusPainted(false);
        resetButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/refresh.png"))); // NOI18N
        resetButton.setBorderPainted(false);
        resetButton.setOpaque(true);
        resetButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                resetButtonActionPerformed(evt);
            }
        });
        mainPanel.add(resetButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(735, 170, 45, 35));
        mainPanel.add(scroll, new org.netbeans.lib.awtextra.AbsoluteConstraints(225, 225, 555, 360));

        getContentPane().add(mainPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 820, 650));

        pack();
    }// </editor-fold>//GEN-END:initComponents
private void accountButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_accountButtonActionPerformed
    new TraineeAccount(traineeId).setVisible(true);
    dispose();
}//GEN-LAST:event_accountButtonActionPerformed
private void purchasesButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_purchasesButtonActionPerformed
    new TraineePurchases(traineeId).setVisible(true);
    dispose();
}//GEN-LAST:event_purchasesButtonActionPerformed
private void logoutButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_logoutButtonActionPerformed
    new loginFrame().setVisible(true);
    dispose();
}//GEN-LAST:event_logoutButtonActionPerformed
private void searchFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchFieldActionPerformed
    if (ready)
        loadPlans();
}//GEN-LAST:event_searchFieldActionPerformed
private void searchButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchButtonActionPerformed
    if (ready)
        loadPlans();
}//GEN-LAST:event_searchButtonActionPerformed
private void priceFilterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_priceFilterActionPerformed
    if (ready)
        loadPlans();
}//GEN-LAST:event_priceFilterActionPerformed
private void coachFilterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_coachFilterActionPerformed
    if (ready)
        loadPlans();
}//GEN-LAST:event_coachFilterActionPerformed
private void resetButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_resetButtonActionPerformed
    if (!ready) {
        return;
    }
    ready = false;
    searchField.setText("");
    priceFilter.setSelectedIndex(0);
    coachFilter.setSelectedIndex(0);
    ready = true;
    loadPlans();
}//GEN-LAST:event_resetButtonActionPerformed
private void helpButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_helpButtonActionPerformed
    new TraineeHelp(traineeId).setVisible(true);
    dispose();
}//GEN-LAST:event_helpButtonActionPerformed
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton accountButton;
    private javax.swing.JComboBox coachFilter;
    private javax.swing.JButton helpButton;
    private javax.swing.JLabel logo;
    private javax.swing.JButton logoutButton;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JComboBox priceFilter;
    private javax.swing.JButton purchasesButton;
    private javax.swing.JButton resetButton;
    private javax.swing.JScrollPane scroll;
    private javax.swing.JButton searchButton;
    private javax.swing.JTextField searchField;
    private javax.swing.JLabel selectedLabel;
    private javax.swing.JSeparator separator;
    private javax.swing.JPanel sidePanel;
    private javax.swing.JLabel subtitleLabel;
    private javax.swing.JLabel titleLabel;
    // End of variables declaration//GEN-END:variables
}
