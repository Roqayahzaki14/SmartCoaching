package smartcoaching.frames;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import smartcoaching.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class TraineeSearchPlansFrame extends JFrame {

    private final Color darkGreen = new Color(57, 69, 46);
    private final Color green = new Color(101, 116, 81);
    private final Color beige = new Color(250, 245, 241);

    private int traineeId;
    private JTextField searchField;
    private JPanel plansPanel;
    private JComboBox<String> priceFilter;
    private JComboBox<String> coachFilter;

    public TraineeSearchPlansFrame(int traineeId) {

        this.traineeId = traineeId;

        setTitle("Smart Coaching - Search Plans");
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

        JLabel search = new JLabel("Search Plans");
        search.setFont(new Font("SansSerif", Font.BOLD, 16));
        search.setForeground(Color.WHITE);
        search.setBackground(green);
        search.setOpaque(true);
        search.setBorder(new EmptyBorder(0, 20, 0, 0));
        search.setBounds(10, 200, 175, 45);
        search.setIcon(new SidebarIcon("search"));
        search.setIconTextGap(10);
        sidebar.add(search);

        JButton purchases = sidebarButton("Purchases", 260);
        JButton logout = sidebarButton("Log out", 540);
        purchases.setIcon(new SidebarIcon("purchases"));
        purchases.setIconTextGap(10);
        sidebar.add(purchases);
        logout.setIcon(new SidebarIcon("logout"));
        logout.setIconTextGap(10);
        sidebar.add(logout);

        // Page title
        JLabel title = new JLabel("Explore Workout Plans");
        title.setFont(new Font("Serif", Font.BOLD, 30));
        title.setForeground(darkGreen);
        title.setBounds(225, 25, 550, 45);
        add(title);

        JLabel subtitle = new JLabel(
                "Find the right plan for you.");

        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 14));
        subtitle.setForeground(Color.GRAY);
        subtitle.setBounds(225, 70, 550, 25);
        add(subtitle);

        // Search field
        searchField = new JTextField();
        searchField.setFont(new Font("SansSerif", Font.PLAIN, 15));
        searchField.setBorder(new EmptyBorder(0, 12, 0, 12));
        searchField.setBounds(225, 115, 420, 40);
        add(searchField);

        smartcoaching.logic.HintText.install(
                searchField, "Search by plan or coach...");

        JButton searchButton = new JButton("Search");
        searchButton.setBackground(green);
        searchButton.setForeground(Color.WHITE);
        searchButton.setFocusPainted(false);
        searchButton.setBounds(655, 115, 125, 40);
        add(searchButton);

        // Filters
        priceFilter = new JComboBox<>(
                new String[]{"All prices", "Lowest price",
                    "Highest price"});

        priceFilter.setBounds(225, 170, 245, 35);
        add(priceFilter);

        coachFilter = new JComboBox<>(
                new String[]{"All coaches"});

        coachFilter.setBounds(480, 170, 245, 35);
        add(coachFilter);

        JButton resetButton = new JButton("\u21BB");
        resetButton.setFont(new Font("Segoe UI Symbol", Font.PLAIN, 20));
        resetButton.setBorder(BorderFactory.createEmptyBorder());
        resetButton.setBackground(green);
        resetButton.setForeground(Color.WHITE);
        resetButton.setBorderPainted(false);
        resetButton.setFocusPainted(false);
        resetButton.setMargin(new Insets(0, 0, 0, 0));
        resetButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        resetButton.setToolTipText("Reset Filters");
        resetButton.setBounds(735, 170, 45, 35);
        add(resetButton);

        // Plans area
        plansPanel = new JPanel();
        plansPanel.setLayout(
                new BoxLayout(plansPanel, BoxLayout.Y_AXIS));
        plansPanel.setBackground(beige);

        JLabel empty = new JLabel("No plans available yet.");
        empty.setFont(new Font("SansSerif", Font.PLAIN, 16));
        empty.setForeground(Color.GRAY);
        empty.setAlignmentX(Component.CENTER_ALIGNMENT);

        plansPanel.add(Box.createVerticalStrut(40));
        plansPanel.add(empty);

        JScrollPane scroll = new JScrollPane(plansPanel);
        scroll.setBorder(null);
        scroll.setBounds(225, 225, 555, 360);
        scroll.setHorizontalScrollBarPolicy(
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        add(scroll);

        // Navigation
        account.addActionListener(e -> {
            new TraineeAccountFrame(traineeId).setVisible(true);
            dispose();
        });

        logout.addActionListener(e -> {
            new loginFrame().setVisible(true);
            dispose();
        });

        purchases.addActionListener(e -> {
            new TraineePurchasesFrame(traineeId).setVisible(true);
            dispose();
        });
        loadCoaches();

        searchButton.addActionListener(e -> loadPlans());

        searchField.addActionListener(e -> loadPlans());

        priceFilter.addActionListener(e -> loadPlans());

        coachFilter.addActionListener(e -> loadPlans());
        resetButton.addActionListener(e -> {
            searchField.setText("");
            priceFilter.setSelectedIndex(0);
            coachFilter.setSelectedIndex(0);
            loadPlans();
        });
        loadPlans();
    }

    private void loadCoaches() {

        String sql = "SELECT DISTINCT full_name "
                + "FROM public.\"Coach\" "
                + "ORDER BY full_name";

        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            coachFilter.removeAllItems();
            coachFilter.addItem("All coaches");

            while (rs.next()) {
                coachFilter.addItem(rs.getString("full_name"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private boolean showCheckout(String name, String price) {

        JDialog dialog = new JDialog(this, "Checkout", true);
        dialog.setSize(440, 530);
        dialog.setResizable(false);
        dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        dialog.setLocationRelativeTo(this);

        JPanel panel = new JPanel(null);
        panel.setBackground(beige);
        dialog.setContentPane(panel);

        boolean[] confirmed = {false};

        // Title
        JLabel title = new JLabel("Checkout");
        title.setFont(new Font("Serif", Font.BOLD, 32));
        title.setForeground(darkGreen);
        title.setBounds(25, 15, 380, 45);
        panel.add(title);

        JLabel subtitle = new JLabel("Review your order before payment.");
        subtitle.setForeground(Color.GRAY);
        subtitle.setBounds(25, 60, 380, 25);
        panel.add(subtitle);

        // Order Summary
        JPanel summary = new JPanel(null);
        summary.setBackground(Color.WHITE);
        summary.setBounds(25, 100, 375, 135);
        panel.add(summary);

        JLabel order = new JLabel("ORDER SUMMARY");
        order.setFont(new Font("SansSerif", Font.BOLD, 13));
        order.setForeground(green);
        order.setBounds(15, 10, 345, 25);
        summary.add(order);

        JLabel plan = new JLabel(name);
        plan.setFont(new Font("Serif", Font.BOLD, 21));
        plan.setForeground(darkGreen);
        plan.setBounds(15, 40, 345, 30);
        summary.add(plan);

        JSeparator line = new JSeparator();
        line.setBounds(15, 80, 345, 2);
        summary.add(line);

        JLabel total = new JLabel("Total");
        total.setFont(new Font("SansSerif", Font.BOLD, 16));
        total.setBounds(15, 90, 100, 30);
        summary.add(total);

        JLabel amount = new JLabel(price + " SAR");
        amount.setFont(new Font("SansSerif", Font.BOLD, 20));
        amount.setForeground(green);
        amount.setHorizontalAlignment(SwingConstants.RIGHT);
        amount.setBounds(150, 90, 210, 30);
        summary.add(amount);

        // Payment Method
        JLabel method = new JLabel("Payment Method");
        method.setFont(new Font("SansSerif", Font.BOLD, 15));
        method.setForeground(darkGreen);
        method.setBounds(25, 245, 375, 25);
        panel.add(method);

        JPanel payment = new JPanel(null);
        payment.setBackground(Color.WHITE);
        payment.setBorder(BorderFactory.createLineBorder(green));
        payment.setBounds(25, 280, 375, 75);
        panel.add(payment);

        JLabel paypal = new JLabel(
                "<html><i><font color='#003087'>Pay</font>"
                + "<font color='#009CDE'>Pal</font></i></html>"
        );

        paypal.setFont(new Font("SansSerif", Font.BOLD, 27));
        paypal.setBounds(20, 5, 200, 35);
        payment.add(paypal);

        JLabel demo = new JLabel("Simulated payment");
        demo.setForeground(Color.GRAY);
        demo.setBounds(20, 40, 330, 25);
        payment.add(demo);

        JLabel note = new JLabel(
                "Demo payment - No real charges",
                SwingConstants.CENTER
        );
        note.setForeground(Color.GRAY);
        note.setBounds(25, 360, 375, 25);
        panel.add(note);

        // Confirm button
        JButton confirm = new JButton("Confirm Payment");
        confirm.setBackground(green);
        confirm.setForeground(Color.WHITE);
        confirm.setFont(new Font("SansSerif", Font.BOLD, 15));
        confirm.setFocusPainted(false);
        confirm.setBorderPainted(false);
        confirm.setCursor(new Cursor(Cursor.HAND_CURSOR));
        confirm.setBounds(25, 395, 375, 40);
        panel.add(confirm);

        // Cancel button
        JButton cancel = new JButton("Cancel");
        cancel.setBackground(beige);
        cancel.setForeground(darkGreen);
        cancel.setBorder(BorderFactory.createLineBorder(green));
        cancel.setFocusPainted(false);
        cancel.setCursor(new Cursor(Cursor.HAND_CURSOR));
        cancel.setBounds(25, 445, 375, 35);
        panel.add(cancel);

        confirm.addActionListener(e -> {
            confirmed[0] = true;
            dialog.dispose();
        });

        cancel.addActionListener(e -> dialog.dispose());

        dialog.setVisible(true);

        return confirmed[0];
    }

    private void buyPlan(long planId, String name, String price) {

        if (!showCheckout(name, price)) {
            return;
        }

        String sql = "INSERT INTO public.\"Purchase\" "
                + "(trainee_id, plan_id, amount_paid, payment_status) "
                + "SELECT ?, plan_id, 0, 'demo' "
                + "FROM public.\"Workout_Plan\" "
                + "WHERE plan_id = ? AND status = 'published' "
                + "ON CONFLICT (trainee_id, plan_id) DO NOTHING";

        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, traineeId);
            ps.setLong(2, planId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                JOptionPane.showMessageDialog(this,
                        "Demo purchase successful!");
            } else {
                JOptionPane.showMessageDialog(this,
                        "Plan already purchased or unavailable.");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Purchase failed.");
            e.printStackTrace();
        }
    }

    private void loadPlans() {

        plansPanel.removeAll();

        String keyword = smartcoaching.logic.HintText.value(searchField);

        String sql = "SELECT p.plan_id, p.plan_name, "
                + "p.description, p.price, c.full_name "
                + "FROM public.\"Workout_Plan\" p "
                + "JOIN public.\"Coach\" c "
                + "ON p.coach_id = c.coach_id "
                + "WHERE p.status = 'published' "
                + "AND (LOWER(p.plan_name) LIKE LOWER(?) "
                + "OR LOWER(c.full_name) LIKE LOWER(?)) ";

        String selectedCoach = (String) coachFilter.getSelectedItem();

        boolean filterCoach = selectedCoach != null
                && !selectedCoach.equals("All coaches");

        if (filterCoach) {
            sql += "AND c.full_name = ? ";
        }

        if ("Lowest price".equals(priceFilter.getSelectedItem())) {
            sql += "ORDER BY p.price ASC";
        } else if ("Highest price".equals(priceFilter.getSelectedItem())) {
            sql += "ORDER BY p.price DESC";
        } else {
            sql += "ORDER BY p.plan_id";
        }

        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");

            if (filterCoach) {
                ps.setString(3, selectedCoach);
            }

            try (ResultSet rs = ps.executeQuery()) {

                boolean found = false;

                while (rs.next()) {

                    found = true;

                    addPlanCard(
                            rs.getLong("plan_id"),
                            rs.getString("plan_name"),
                            rs.getString("full_name"),
                            rs.getString("description"),
                            rs.getString("price"));
                }

                if (!found) {
                    JLabel empty = new JLabel("No plans available yet.");
                    empty.setForeground(Color.GRAY);
                    empty.setAlignmentX(Component.CENTER_ALIGNMENT);
                    plansPanel.add(empty);
                }
            }
        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Error loading workout plans.");

            e.printStackTrace();
        }

        plansPanel.revalidate();
        plansPanel.repaint();
    }

    private void addPlanCard(long planId, String name,
            String coach, String description, String price) {

        JPanel card = new JPanel(null);
        card.setBackground(Color.WHITE);
        card.setPreferredSize(new Dimension(530, 145));
        card.setMaximumSize(new Dimension(Short.MAX_VALUE, 145));

        JLabel planName = new JLabel(name);
        planName.setFont(new Font("Serif", Font.BOLD, 23));
        planName.setForeground(darkGreen);
        planName.setBounds(20, 10, 490, 35);
        card.add(planName);

        JLabel coachName = new JLabel("Coach: " + coach);
        coachName.setFont(new Font("SansSerif", Font.PLAIN, 14));
        coachName.setForeground(Color.GRAY);
        coachName.setBounds(20, 50, 490, 25);
        card.add(coachName);

        JLabel planPrice = new JLabel(price + " SAR");
        planPrice.setFont(new Font("SansSerif", Font.BOLD, 18));
        planPrice.setForeground(green);
        planPrice.setBounds(20, 95, 180, 30);
        card.add(planPrice);

        JButton details = new JButton("View Details");
        details.setBackground(green);
        details.setForeground(Color.WHITE);
        details.setFocusPainted(false);
        details.setBorderPainted(false);
        details.setBounds(225, 95, 135, 35);
        card.add(details);

        JButton buy = new JButton("Buy Plan");
        buy.setBackground(green);
        buy.setForeground(Color.WHITE);
        buy.setFocusPainted(false);
        buy.setBorderPainted(false);
        buy.setBounds(370, 95, 135, 35);
        card.add(buy);

        buy.addActionListener(e -> buyPlan(planId, name, price));

        details.addActionListener(e
                -> JOptionPane.showMessageDialog(this,
                        name + "\n\nCoach: " + coach
                        + "\n\n" + (description == null
                                ? "No description" : description)
                        + "\n\nPrice: " + price + " SAR",
                        "Plan Details",
                        JOptionPane.PLAIN_MESSAGE));

        plansPanel.add(card);
        plansPanel.add(Box.createVerticalStrut(12));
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
}
