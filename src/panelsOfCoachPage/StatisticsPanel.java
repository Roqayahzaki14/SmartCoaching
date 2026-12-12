 
package panelsOfCoachPage;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.math.BigDecimal;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import smartcoaching.DBConnection;
import smartcoaching.logic.Session;

/**
 *
 * @author roqayahzaki
 */
public class StatisticsPanel extends javax.swing.JPanel {

    
    
    private final Color darkGreen = new Color(57, 69, 46);
    private final Color green = new Color(101, 116, 81);
    private final JLabel balanceValue = new JLabel("0 SAR");
    private final JLabel salesValue = new JLabel("0");
    private final JLabel plansValue = new JLabel("0");
    private final JLabel ratingValue = new JLabel("-");
    private final DefaultTableModel tableModel = new DefaultTableModel(
            new String[]{"Plan", "Price (SAR)", "Sales", "Earned (SAR)", "Avg rating"}, 0) {
        @Override public boolean isCellEditable(int r, int c) { return false; }
    };

    
    /**
     * Creates new form StatisticsPanel
     */
    public StatisticsPanel() {
        initComponents();
        removeAll();
        setBackground(new Color(250, 245, 241));
        setLayout(new BorderLayout(0, 16));
        setBorder(BorderFactory.createEmptyBorder(20, 24, 20, 24));

        // Balance card
        JPanel balanceCard = new JPanel(new BorderLayout());
        balanceCard.setBackground(darkGreen);
        balanceCard.setBorder(BorderFactory.createEmptyBorder(18, 24, 18, 24));
        JLabel balanceTitle = new JLabel("Your balance");
        balanceTitle.setForeground(new Color(225, 231, 215));
        balanceTitle.setFont(new Font("SansSerif", Font.PLAIN, 14));
        balanceValue.setForeground(Color.WHITE);
        balanceValue.setFont(new Font("Serif", Font.BOLD, 40));
        balanceCard.add(balanceTitle, BorderLayout.NORTH);
        balanceCard.add(balanceValue, BorderLayout.CENTER);

        // Small cards
        JPanel small = new JPanel(new GridLayout(1, 3, 12, 0));
        small.setOpaque(false);
        small.add(smallCard("Plans sold", salesValue));
        small.add(smallCard("Published plans", plansValue));
        small.add(smallCard("Average rating", ratingValue));

        JPanel top = new JPanel(new BorderLayout(0, 12));
        top.setOpaque(false);
        top.add(balanceCard, BorderLayout.NORTH);
        top.add(small, BorderLayout.CENTER);
        add(top, BorderLayout.NORTH);

        // Per-plan table
        JTable table = new JTable(tableModel);
        table.setRowHeight(28);
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 13));
        JScrollPane sp = new JScrollPane(table);
        sp.setBorder(BorderFactory.createLineBorder(new Color(229, 226, 220)));
        add(sp, BorderLayout.CENTER);

        addComponentListener(new ComponentAdapter() {
            @Override public void componentShown(ComponentEvent e) { load(); }
        });
        load();
    }

    private JPanel smallCard(String title, JLabel value) {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(Color.WHITE);
        p.setBorder(BorderFactory.createEmptyBorder(12, 16, 12, 16));
        JLabel t = new JLabel(title);
        t.setForeground(Color.GRAY);
        value.setFont(new Font("Serif", Font.BOLD, 26));
        value.setForeground(green);
        p.add(t, BorderLayout.NORTH);
        p.add(value, BorderLayout.CENTER);
        return p;
    }

    private void load() {
        if (Session.getUser() == null) return;
        final int coachId = Session.getUser().getId();

        new SwingWorker<Object[], Void>() {
            @Override protected Object[] doInBackground() throws Exception {
                java.util.List<Object[]> rows = new java.util.ArrayList<>();
                BigDecimal balance = BigDecimal.ZERO;
                int sales = 0;
                double ratingSum = 0; int ratingCount = 0;

                String sql = "SELECT p.plan_name, p.price, COUNT(pu.purchase_id) AS sales, "
                        + "AVG(pu.rating) AS avg_rating, COUNT(pu.rating) AS rated "
                        + "FROM public.\"Workout_Plan\" p "
                        + "LEFT JOIN public.\"Purchase\" pu ON pu.plan_id = p.plan_id "
                        + "AND LOWER(pu.payment_status) IN ('demo', 'completed') "
                        + "WHERE p.coach_id = ? "
                        + "GROUP BY p.plan_id, p.plan_name, p.price ORDER BY sales DESC, p.plan_name";
                try (Connection con = DBConnection.getConnection();
                     PreparedStatement ps = con.prepareStatement(sql)) {
                    ps.setInt(1, coachId);
                    try (ResultSet rs = ps.executeQuery()) {
                        while (rs.next()) {
                            BigDecimal price = rs.getBigDecimal("price");
                            int planSales = rs.getInt("sales");
                            BigDecimal earned = price.multiply(BigDecimal.valueOf(planSales));
                            double avg = rs.getDouble("avg_rating");
                            int rated = rs.getInt("rated");
                            balance = balance.add(earned);
                            sales += planSales;
                            ratingSum += avg * rated;
                            ratingCount += rated;
                            rows.add(new Object[]{rs.getString("plan_name"), fmt(price), planSales,
                                fmt(earned), rated == 0 ? "-" : String.format("%.1f", avg)});
                        }
                    }
                }
                return new Object[]{rows, balance, sales,
                    ratingCount == 0 ? "-" : String.format("%.1f / 5", ratingSum / ratingCount)};
            }

            @Override @SuppressWarnings("unchecked") protected void done() {
                try {
                    Object[] r = get();
                    java.util.List<Object[]> rows = (java.util.List<Object[]>) r[0];
                    tableModel.setRowCount(0);
                    for (Object[] row : rows) tableModel.addRow(row);
                    balanceValue.setText(fmt((BigDecimal) r[1]) + " SAR");
                    salesValue.setText(String.valueOf(r[2]));
                    plansValue.setText(String.valueOf(rows.size()));
                    ratingValue.setText((String) r[3]);
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(StatisticsPanel.this, "Error loading statistics.");
                }
            }
        }.execute();
    }

    private String fmt(BigDecimal v) {
        return v.stripTrailingZeros().toPlainString();
    
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 820, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 520, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
