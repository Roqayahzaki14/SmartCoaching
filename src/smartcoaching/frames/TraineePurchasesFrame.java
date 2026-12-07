package smartcoaching.frames;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import smartcoaching.DBConnection;

public class TraineePurchasesFrame extends JFrame {

    private final Color darkGreen = new Color(57, 69, 46);
    private final Color green = new Color(101, 116, 81);
    private final Color beige = new Color(250, 245, 241);

    private int traineeId;
    private JPanel purchasesPanel;

    public TraineePurchasesFrame(int traineeId) {

        this.traineeId = traineeId;

        setTitle("Smart Coaching - Purchases");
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
        JButton account = sidebarButton("My Account", 140);
        account.setIcon(new SidebarIcon("account"));
        account.setIconTextGap(10);
        sidebar.add(account);

        JButton search = sidebarButton("Search Plans", 200);
        search.setIcon(new SidebarIcon("search"));
        search.setIconTextGap(10);
        sidebar.add(search);

        JLabel purchases = new JLabel("Purchases");
        purchases.setFont(new Font("SansSerif", Font.BOLD, 16));
        purchases.setForeground(Color.WHITE);
        purchases.setBackground(green);
        purchases.setOpaque(true);
        purchases.setBorder(new EmptyBorder(0, 20, 0, 0));
        purchases.setBounds(10, 260, 175, 45);
        purchases.setIcon(new SidebarIcon("purchases"));
        purchases.setIconTextGap(10);
        sidebar.add(purchases);

        JButton logout = sidebarButton("Log out", 540);
        logout.setIcon(new SidebarIcon("logout"));
        logout.setIconTextGap(10);
        sidebar.add(logout);

        // Page title
        JLabel title = new JLabel("My Purchases");
        title.setFont(new Font("Serif", Font.BOLD, 34));
        title.setForeground(darkGreen);
        title.setBounds(225, 25, 550, 50);
        add(title);

        JLabel subtitle = new JLabel(
                "View your purchased workout plans.");
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 15));
        subtitle.setForeground(Color.GRAY);
        subtitle.setBounds(225, 75, 550, 30);
        add(subtitle);

        // Purchases list
        purchasesPanel = new JPanel();
        purchasesPanel.setLayout(
                new BoxLayout(purchasesPanel, BoxLayout.Y_AXIS));
        purchasesPanel.setBackground(beige);

        JScrollPane scroll = new JScrollPane(purchasesPanel);
        scroll.setBorder(null);
        scroll.setBounds(225, 125, 555, 460);
        scroll.setHorizontalScrollBarPolicy(
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        add(scroll);

        // Navigation
        account.addActionListener(e -> {
            new TraineeAccountFrame(traineeId).setVisible(true);
            dispose();
        });

        search.addActionListener(e -> {
            new TraineeSearchPlansFrame(traineeId).setVisible(true);
            dispose();
        });

        logout.addActionListener(e -> {
            new loginFrame().setVisible(true);
            dispose();
        });

        loadPurchases();
    }

    private int getSavedRating(long purchaseId) {

        String sql = "SELECT rating FROM public.\"Purchase\" "
                + "WHERE purchase_id = ? AND trainee_id = ?";

        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setLong(1, purchaseId);
            ps.setInt(2, traineeId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("rating");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }

    private void removePlan(long purchaseId, String name) {

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to remove " + name + "?",
                "Remove Plan",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        String sql = "DELETE FROM public.\"Purchase\" "
                + "WHERE purchase_id = ? "
                + "AND trainee_id = ? "
                + "AND LOWER(payment_status) = 'demo'";

        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setLong(1, purchaseId);
            ps.setInt(2, traineeId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                JOptionPane.showMessageDialog(this,
                        "Plan removed successfully!");

                loadPurchases();
            } else {
                JOptionPane.showMessageDialog(this,
                        "Unable to remove plan.");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Error removing plan.");
            e.printStackTrace();
        }
    }

    private void loadPurchases() {

        purchasesPanel.removeAll();

        String sql = "SELECT pu.purchase_id, p.plan_name, p.description, "
                + "p.price, c.full_name, "
                + "pu.purchase_date, pu.payment_status, "
                + "pu.amount_paid "
                + "FROM public.\"Purchase\" pu "
                + "JOIN public.\"Workout_Plan\" p "
                + "ON pu.plan_id = p.plan_id "
                + "JOIN public.\"Coach\" c "
                + "ON p.coach_id = c.coach_id "
                + "WHERE pu.trainee_id = ? "
                + "ORDER BY pu.purchase_date DESC";

        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, traineeId);

            try (ResultSet rs = ps.executeQuery()) {

                boolean found = false;

                while (rs.next()) {

                    found = true;

                    addPurchaseCard(
                            rs.getLong("purchase_id"),
                            rs.getString("plan_name"),
                            rs.getString("full_name"),
                            rs.getString("description"),
                            rs.getString("price"),
                            rs.getDate("purchase_date").toString(),
                            rs.getString("payment_status"),
                            rs.getString("amount_paid")
                    );
                }

                if (!found) {
                    JLabel empty = new JLabel(
                            "You have no purchases yet.");
                    empty.setFont(
                            new Font("SansSerif", Font.PLAIN, 16));
                    empty.setForeground(Color.GRAY);
                    empty.setAlignmentX(Component.CENTER_ALIGNMENT);

                    purchasesPanel.add(Box.createVerticalStrut(40));
                    purchasesPanel.add(empty);
                }
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Error loading purchases.");
            e.printStackTrace();
        }

        purchasesPanel.revalidate();
        purchasesPanel.repaint();
    }

    private void addPurchaseCard(long purchaseId, String name, String coach,
            String description, String price, String date,
            String status, String amountPaid) {

        JPanel card = new JPanel(null);
        card.setBackground(Color.WHITE);
        card.setPreferredSize(new Dimension(530, 240));
        card.setMaximumSize(new Dimension(Short.MAX_VALUE, 240));

        JLabel planName = new JLabel(name);
        planName.setFont(new Font("Serif", Font.BOLD, 23));
        planName.setForeground(darkGreen);
        planName.setBounds(20, 10, 490, 35);
        card.add(planName);

        JLabel coachName = new JLabel("Coach: " + coach);
        coachName.setForeground(Color.GRAY);
        coachName.setBounds(20, 50, 490, 25);
        card.add(coachName);

        JLabel purchaseDate = new JLabel("Purchased on: " + date);
        purchaseDate.setForeground(Color.GRAY);
        purchaseDate.setBounds(20, 80, 490, 25);
        card.add(purchaseDate);

        JLabel paymentStatus = new JLabel(
                "demo".equalsIgnoreCase(status)
                ? "Demo Purchase" : "Status: " + status);

        paymentStatus.setFont(
                new Font("SansSerif", Font.BOLD, 14));
        paymentStatus.setForeground(green);
        paymentStatus.setBounds(20, 110, 300, 25);
        card.add(paymentStatus);

        JLabel planPrice = new JLabel(price + " SAR");
        planPrice.setFont(new Font("SansSerif", Font.BOLD, 18));
        planPrice.setForeground(darkGreen);
        planPrice.setBounds(20, 140, 180, 30);
        card.add(planPrice);

        JButton details = new JButton("View Workout");
        details.setBackground(green);
        details.setForeground(Color.WHITE);
        details.setFocusPainted(false);
        details.setBorderPainted(false);
        details.setBounds(185, 185, 155, 35);
        card.add(details);
        JButton remove = new JButton("Remove Plan");
        remove.setBackground(new Color(163, 76, 76));
        remove.setForeground(Color.WHITE);
        remove.setFocusPainted(false);
        remove.setBorderPainted(false);
        remove.setBounds(355, 185, 150, 35);
        remove.setVisible("demo".equalsIgnoreCase(status));
        card.add(remove);

        remove.addActionListener(e -> removePlan(purchaseId, name));

        details.addActionListener(e -> {
            new TraineeWorkoutFrame(
                    traineeId, purchaseId, name
            ).setVisible(true);
        });
        JButton rate = new JButton("Rate Plan");
        rate.setBackground(green);
        rate.setForeground(Color.WHITE);
        rate.setFocusPainted(false);
        rate.setBorderPainted(false);
        rate.setBounds(20, 185, 150, 35);
        card.add(rate);

        rate.setVisible("demo".equalsIgnoreCase(status));

        rate.addActionListener(e -> ratePlan(purchaseId));
        purchasesPanel.add(card);
        purchasesPanel.add(Box.createVerticalStrut(12));
    }

    private void ratePlan(long purchaseId) {

        JPanel panel = new JPanel(new BorderLayout(0, 15));
        panel.setBackground(beige);
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("Rate Your Plan", SwingConstants.CENTER);
        title.setFont(new Font("Serif", Font.BOLD, 26));
        title.setForeground(darkGreen);
        panel.add(title, BorderLayout.NORTH);

        JPanel starsPanel = new JPanel(new FlowLayout());
        starsPanel.setBackground(beige);

        int[] selectedRating = {getSavedRating(purchaseId)};
        JButton[] stars = new JButton[5];

        for (int i = 0; i < 5; i++) {

            final int value = i + 1;

            stars[i] = new JButton(
                    i < selectedRating[0] ? "\u2605" : "\u2606");
            stars[i].setFont(new Font("Segoe UI Symbol", Font.PLAIN, 32));
            stars[i].setForeground(new Color(190, 155, 65));
            stars[i].setContentAreaFilled(false);
            stars[i].setBorderPainted(false);
            stars[i].setFocusPainted(false);

            stars[i].addActionListener(e -> {

                selectedRating[0] = value;

                for (int j = 0; j < 5; j++) {
                    stars[j].setText(
                            j < value ? "\u2605" : "\u2606");
                }
            });

            starsPanel.add(stars[i]);
        }

        panel.add(starsPanel, BorderLayout.CENTER);

        int result = JOptionPane.showOptionDialog(
                this, panel, "Rate Plan",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE,
                null,
                new String[]{"Submit Rating", "Cancel"},
                "Submit Rating");

        if (result != 0) {
            return;
        }

        if (selectedRating[0] == 0) {
            JOptionPane.showMessageDialog(this,
                    "Please select a rating.");
            return;
        }

        int rating = selectedRating[0];
        String sql = "UPDATE public.\"Purchase\" "
                + "SET rating = ? "
                + "WHERE purchase_id = ? "
                + "AND trainee_id = ? "
                + "AND LOWER(payment_status) = 'demo'";

        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, rating);
            ps.setLong(2, purchaseId);
            ps.setInt(3, traineeId);

            if (ps.executeUpdate() == 1) {
                JOptionPane.showMessageDialog(this,
                        "Rating submitted successfully!");
            } else {
                JOptionPane.showMessageDialog(this,
                        "Purchase not found or not eligible.");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Error submitting rating.");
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
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setBorder(new EmptyBorder(0, 20, 0, 0));
        button.setBounds(10, y, 175, 45);

        return button;
    }
}
