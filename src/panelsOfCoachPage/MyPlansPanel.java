
package panelsOfCoachPage;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.sql.*;
import javax.swing.*;
import smartcoaching.DBConnection;
import smartcoaching.logic.Session;
/**
 *
 * @author roqayahzaki
 */
public class MyPlansPanel extends javax.swing.JPanel {

    
    
    private final JPanel listPanel = new JPanel();
    private final Color green = new Color(101, 116, 81);
    private final Color darkGreen = new Color(57, 69, 46);

    
    /**
     * Creates new form MyPlansPanel
     */
    public MyPlansPanel() {
        initComponents();
        
        removeAll();
        setLayout(new BorderLayout());
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
        listPanel.setBackground(new Color(250, 245, 241));
        JScrollPane sp = new JScrollPane(listPanel);
        sp.setBorder(BorderFactory.createEmptyBorder());
        sp.getVerticalScrollBar().setUnitIncrement(16);
        add(sp, BorderLayout.CENTER);

        addComponentListener(new ComponentAdapter() {
            @Override public void componentShown(ComponentEvent e) { loadPlans(); }
        });
        loadPlans();
    }

    private void loadPlans() {
        if (Session.getUser() == null) return;
        final int coachId = Session.getUser().getId();
        listPanel.removeAll();
        listPanel.add(new JLabel("Loading plans..."));
        listPanel.revalidate(); listPanel.repaint();

        new SwingWorker<java.util.List<Object[]>, Void>() {
            @Override protected java.util.List<Object[]> doInBackground() throws Exception {
                java.util.List<Object[]> rows = new java.util.ArrayList<>();
                String sql = "SELECT p.plan_id, p.plan_name, p.price, p.status, p.pdf_url, p.created_at, "
                        + "(SELECT COUNT(*) FROM public.\"Purchase\" pu WHERE pu.plan_id = p.plan_id) AS sales, "
                        + "(SELECT AVG(pu.rating) FROM public.\"Purchase\" pu WHERE pu.plan_id = p.plan_id) AS avg_rating "
                        + "FROM public.\"Workout_Plan\" p WHERE p.coach_id = ? ORDER BY p.created_at DESC";
                try (Connection con = DBConnection.getConnection();
                     PreparedStatement ps = con.prepareStatement(sql)) {
                    ps.setInt(1, coachId);
                    try (ResultSet rs = ps.executeQuery()) {
                        while (rs.next()) {
                            rows.add(new Object[]{rs.getLong(1), rs.getString(2), rs.getString(3),
                                rs.getString(4), rs.getString(5), rs.getString(6),
                                rs.getInt(7), rs.getObject(8) == null ? null : rs.getDouble(8)});
                        }
                    }
                }
                return rows;
            }
            @Override protected void done() {
                listPanel.removeAll();
                try {
                    for (Object[] r : get()) addCard(r);
                    if (listPanel.getComponentCount() == 0)
                        listPanel.add(new JLabel("You have not published any plans yet."));
                } catch (Exception e) {
                    listPanel.add(new JLabel("Error loading plans."));
                }
                listPanel.revalidate(); listPanel.repaint();
            }
        }.execute();
    }

    private void addCard(Object[] r) {
        long id = (Long) r[0];
        String name = (String) r[1];
        String price = new java.math.BigDecimal((String) r[2]).stripTrailingZeros().toPlainString();
        String status = (String) r[3];
        String pdfUrl = (String) r[4];
        String created = r[5] == null ? "" : ((String) r[5]).substring(0, Math.min(10, ((String) r[5]).length()));
        int sales = (Integer) r[6];
        Double avg = (Double) r[7];

        JPanel card = new JPanel(new BorderLayout(8, 8));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createEmptyBorder(14, 18, 14, 18));
        card.setPreferredSize(new Dimension(560, 150));
        card.setMaximumSize(new Dimension(Short.MAX_VALUE, 150));

        JLabel title = new JLabel(name + "  (" + status + ")");
        title.setFont(new Font("Serif", Font.BOLD, 22));
        title.setForeground(darkGreen);
        card.add(title, BorderLayout.NORTH);

        JPanel info = new JPanel(new GridLayout(3, 1));
        info.setOpaque(false);
        info.add(new JLabel("Price: " + price + " SAR     Created: " + created));
        info.add(new JLabel("Sales: " + sales));
        info.add(new JLabel("Rating: " + (avg == null ? "No ratings yet" : String.format("%.1f / 5", avg))));
        card.add(info, BorderLayout.CENTER);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        actions.setOpaque(false);
        JButton open = new JButton("Open PDF");
        JButton delete = new JButton("Delete");
        for (JButton b : new JButton[]{open, delete}) {
            b.setForeground(Color.WHITE);
            b.setOpaque(true);
            b.setBorderPainted(false);
            b.setFocusPainted(false);
            actions.add(b);
        }
        open.setBackground(green);
        delete.setBackground(new Color(163, 76, 76));
        open.setEnabled(pdfUrl != null);
        // Deleting a plan also deletes trainees' purchases of it (ON DELETE CASCADE), so only allow it with no sales
        delete.setEnabled(sales == 0);
        if (sales > 0) delete.setToolTipText("Plans that have been purchased cannot be deleted.");

        open.addActionListener(e -> {
            try { Desktop.getDesktop().browse(new java.net.URI(pdfUrl)); }
            catch (Exception ex) { JOptionPane.showMessageDialog(this, "Could not open the PDF."); }
        });
        delete.addActionListener(e -> deletePlan(id, name));
        card.add(actions, BorderLayout.SOUTH);

        listPanel.add(card);
        listPanel.add(Box.createVerticalStrut(12));
    }

    private void deletePlan(long id, String name) {
        if (JOptionPane.showConfirmDialog(this, "Delete \"" + name + "\"?", "Delete plan",
                JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) return;
        String sql = "DELETE FROM public.\"Workout_Plan\" WHERE plan_id = ? AND coach_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setLong(1, id);
            ps.setInt(2, Session.getUser().getId());
            ps.executeUpdate();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error deleting plan: " + e.getMessage());
        }
        loadPlans();
    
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
