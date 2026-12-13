package smartcoaching.frames;
import javax.swing.*;
import java.awt.*;
import java.sql.*;
import smartcoaching.DBConnection;

public class TraineePurchases extends JFrame {
    private int traineeId;
    private final JPanel purchasesPanel = new JPanel();
    private final Color green = new Color(101,116,81);
    private final Color darkGreen = new Color(57,69,46);
    public TraineePurchases() {
        initComponents();
        accountButton.setBorderPainted(false); accountButton.setContentAreaFilled(false); accountButton.setOpaque(false); accountButton.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        searchButton.setBorderPainted(false); searchButton.setContentAreaFilled(false); searchButton.setOpaque(false); searchButton.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        logoutButton.setBorderPainted(false); logoutButton.setContentAreaFilled(false); logoutButton.setOpaque(false); logoutButton.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        
        helpButton.setBorderPainted(false); helpButton.setContentAreaFilled(false); helpButton.setOpaque(false); helpButton.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        getContentPane().setPreferredSize(new Dimension(820,650));
        pack();
        setLocationRelativeTo(null);
        purchasesPanel.setLayout(new BoxLayout(purchasesPanel, BoxLayout.Y_AXIS));
        purchasesPanel.setBackground(new Color(250,245,241));
        scroll.setViewportView(purchasesPanel);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
    }
    public TraineePurchases(int traineeId) {
        this();
        this.traineeId = traineeId;
        loadPurchases();
    }
    private void loadPurchases() {
        purchasesPanel.removeAll(); purchasesPanel.add(new JLabel("Loading purchases..."));
        purchasesPanel.revalidate(); purchasesPanel.repaint();
        new SwingWorker<java.util.List<Object[]>, Void>() {
            protected java.util.List<Object[]> doInBackground() throws Exception {
                java.util.List<Object[]> rows = new java.util.ArrayList<>();
        String sql = "SELECT pu.purchase_id, p.plan_name, p.price, c.full_name, pu.purchase_date, pu.payment_status, pu.rating "
                + "FROM public.\"Purchase\" pu JOIN public.\"Workout_Plan\" p ON pu.plan_id=p.plan_id "
                + "JOIN public.\"Coach\" c ON p.coach_id=c.coach_id WHERE pu.trainee_id=? AND LOWER(pu.payment_status) IN ('demo', 'completed') ORDER BY pu.purchase_date DESC";
                try(Connection con=DBConnection.getConnection(); PreparedStatement ps=con.prepareStatement(sql)) {
                    ps.setInt(1,traineeId);
                    try(ResultSet rs=ps.executeQuery()) {
                        while(rs.next()) rows.add(new Object[]{rs.getLong(1),rs.getString(2),rs.getString(4),rs.getString(3),rs.getString(5),rs.getString(6),rs.getInt(7)});
                    }
                }
                return rows;
            }
            protected void done() {
                if(!isDisplayable()) return;
                purchasesPanel.removeAll();
                try {
                    for(Object[] r:get()) addCard((Long)r[0],(String)r[1],(String)r[2],(String)r[3],(String)r[4],(String)r[5],(Integer)r[6]);
                    if(purchasesPanel.getComponentCount()==0) purchasesPanel.add(new JLabel("You have no purchases yet."));
                } catch(Exception e) { purchasesPanel.add(new JLabel("Error loading purchases.")); }
                purchasesPanel.revalidate(); purchasesPanel.repaint();
            }
        }.execute();
    }
    private void addCard(long id,String name,String coach,String price,String date,String status,int rating) {
        JPanel card=new JPanel(new BorderLayout(8,8));
        card.setBackground(Color.WHITE);
        
        card.setBorder(BorderFactory.createEmptyBorder(14,18,14,18));
        card.setPreferredSize(new Dimension(530,200));
        card.setMaximumSize(new Dimension(Short.MAX_VALUE,200));
        JLabel title=new JLabel(name);
        title.setFont(new Font("Serif",Font.BOLD,23)); title.setForeground(darkGreen);
        card.add(title,BorderLayout.NORTH);
        JPanel info=new JPanel(new GridLayout(4,1)); info.setOpaque(false);
        info.add(new JLabel("Coach: "+coach));
        info.add(new JLabel("Purchased on: "+(date==null?"Not available":date.substring(0,Math.min(10,date.length())))));
        boolean simulated="demo".equalsIgnoreCase(status);
        info.add(new JLabel(simulated?"Practice purchase - 0 SAR":"Status: "+status));
        JLabel amount=new JLabel(new java.math.BigDecimal(price).stripTrailingZeros().toPlainString()+" SAR");
        amount.setFont(new Font("SansSerif",Font.BOLD,19)); amount.setForeground(green); info.add(amount);
        card.add(info,BorderLayout.CENTER);
        JPanel actions=new JPanel(new FlowLayout(FlowLayout.RIGHT,8,0)); actions.setOpaque(false);
        JButton rate=new JButton("Rate Plan"), view=new JButton("View Workout"), remove=new JButton("Remove Plan");
        for(JButton b:new JButton[]{rate,view,remove}) { b.setBackground(green); b.setForeground(Color.WHITE); b.setFocusPainted(false); b.setBorderPainted(false); if (b != remove) new smartcoaching.logic.RoundedButtons(b, b.getBackground()); else { b.setContentAreaFilled(true); b.setOpaque(true); } b.setBorderPainted(false); actions.add(b); }
        remove.setBackground(new Color(163,76,76)); rate.setVisible(simulated); remove.setVisible(simulated);
        rate.addActionListener(e->ratePlan(id,rating));
        view.addActionListener(e->downloadPdf(id,name));
        remove.addActionListener(e->removePlan(id,name));
        card.add(actions,BorderLayout.SOUTH); purchasesPanel.add(card); purchasesPanel.add(Box.createVerticalStrut(12));
    }
    
        private void downloadPdf(long purchaseId, String planName) {
        // Look up the PDF link, making sure this purchase belongs to this trainee
        String url = null;
        String sql = "SELECT p.pdf_url FROM public.\"Purchase\" pu "
                + "JOIN public.\"Workout_Plan\" p ON pu.plan_id=p.plan_id "
                + "WHERE pu.purchase_id=? AND pu.trainee_id=?";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setLong(1, purchaseId);
            ps.setInt(2, traineeId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) url = rs.getString(1);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Could not read the plan.");
            return;
        }
        if (url == null || url.isBlank()) {
            JOptionPane.showMessageDialog(this, "This plan has no PDF yet.");
            return;
        }

        JFileChooser chooser = new JFileChooser(System.getProperty("user.home") + "/Desktop");
        chooser.setSelectedFile(new java.io.File(planName.replaceAll("[^A-Za-z0-9 _-]", "") + ".pdf"));
        if (chooser.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) return;
        final java.io.File target = chooser.getSelectedFile();
        final String pdfUrl = url;

        new SwingWorker<Void, Void>() {
            @Override protected Void doInBackground() throws Exception {
                java.net.http.HttpRequest req = java.net.http.HttpRequest.newBuilder()
                        .uri(java.net.URI.create(pdfUrl)).build();
                java.net.http.HttpResponse<java.nio.file.Path> res = java.net.http.HttpClient.newHttpClient()
                        .send(req, java.net.http.HttpResponse.BodyHandlers.ofFile(target.toPath()));
                if (res.statusCode() != 200) throw new RuntimeException("HTTP " + res.statusCode());
                return null;
            }
            @Override protected void done() {
                try {
                    get();
                    JOptionPane.showMessageDialog(TraineePurchases.this, "Plan saved to:\n" + target.getAbsolutePath());
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(TraineePurchases.this, "Download failed: " + ex.getMessage());
                }
            }
        }.execute();
    }
        
    private void ratePlan(long id,int rating) {
        JDialog dialog = new JDialog(this,"Rate Plan",true);
        JPanel panel = new JPanel(new BorderLayout(0,20));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(24,24,24,24));
        JLabel title = new JLabel("Your Rating",SwingConstants.CENTER);
        title.setFont(new Font("Serif",Font.BOLD,28));
        title.setForeground(darkGreen); panel.add(title,BorderLayout.NORTH);
        JPanel starsPanel = new JPanel(new GridLayout(1,5));
        starsPanel.setOpaque(false);
        Icon full = new ImageIcon(getClass().getResource("/images/fullStar.png"));
        Icon empty = new ImageIcon(getClass().getResource("/images/emptyStar.png"));
        int[] selected = {rating};
        JButton[] stars = new JButton[5];
        for(int i=0;i<5;i++) {
            final int value=i+1;
            stars[i]=new JButton(i<rating?full:empty);
            stars[i].setFont(new Font("Segoe UI Symbol",Font.PLAIN,32));
            stars[i].setForeground(new Color(190,155,65));
            stars[i].setBorderPainted(false); stars[i].setContentAreaFilled(false);
            stars[i].setFocusPainted(false);
            stars[i].addActionListener(e -> {
                selected[0]=value;
                for(int j=0;j<5;j++) stars[j].setIcon(j<value?full:empty);
            });
            starsPanel.add(stars[i]);
        }
        panel.add(starsPanel,BorderLayout.CENTER);
        JButton submit=new JButton("Submit Rating");
        submit.setBackground(green); submit.setForeground(Color.WHITE);
        new smartcoaching.logic.RoundedButtons(submit, submit.getBackground()); submit.setBorderPainted(false);
        boolean[] accepted={false};
        submit.addActionListener(e -> {
            if(selected[0]<1 || selected[0]>5) { JOptionPane.showMessageDialog(dialog,"Please select a rating."); return; }
            accepted[0]=true; dialog.dispose();
        });
        panel.add(submit,BorderLayout.SOUTH);
        dialog.setContentPane(panel); dialog.setSize(420,260);
        dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        dialog.setLocationRelativeTo(this); dialog.setResizable(false); dialog.setVisible(true);
        if(!accepted[0]) return;
        String sql="UPDATE public.\"Purchase\" SET rating=? WHERE purchase_id=? AND trainee_id=? AND LOWER(payment_status)='demo'";
        try(Connection con=DBConnection.getConnection(); PreparedStatement ps=con.prepareStatement(sql)) {
            ps.setInt(1,selected[0]); ps.setLong(2,id); ps.setInt(3,traineeId);
            JOptionPane.showMessageDialog(this,ps.executeUpdate()==1?"Rating submitted successfully!":"Unable to submit rating.");
        } catch(Exception e) { JOptionPane.showMessageDialog(this,"Error submitting rating."); }
        loadPurchases();
    }
    private void removePlan(long id,String name) {
        if(JOptionPane.showConfirmDialog(this,"Remove "+name+"?","Remove Plan",JOptionPane.YES_NO_OPTION)!=JOptionPane.YES_OPTION) return;
        String sql="DELETE FROM public.\"Purchase\" WHERE purchase_id=? AND trainee_id=? AND LOWER(payment_status)='demo'";
        try(Connection con=DBConnection.getConnection(); PreparedStatement ps=con.prepareStatement(sql)) {
            ps.setLong(1,id); ps.setInt(2,traineeId);
            JOptionPane.showMessageDialog(this,ps.executeUpdate()==1?"Plan removed successfully!":"Unable to remove plan.");
        } catch(Exception e) { JOptionPane.showMessageDialog(this,"Error removing plan."); }
        loadPurchases();
    }
public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new TraineePurchases(1).setVisible(true));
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
        helpButton = new javax.swing.JButton();
        titleLabel = new javax.swing.JLabel();
        subtitleLabel = new javax.swing.JLabel();
        scroll = new javax.swing.JScrollPane();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Smart Coaching - Purchases");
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
        selectedLabel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/bag.png"))); // NOI18N
        selectedLabel.setText("Purchases");
        selectedLabel.setOpaque(true);
        sidePanel.add(selectedLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 260, 175, 45));

        helpButton.setBackground(new java.awt.Color(57, 69, 46));
        helpButton.setFont(new java.awt.Font("SansSerif", 0, 16)); // NOI18N
        helpButton.setForeground(new java.awt.Color(255, 255, 255));
        helpButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/help.png"))); // NOI18N
        helpButton.setText("Help");
        helpButton.setBorderPainted(false);
        helpButton.setContentAreaFilled(false);
        helpButton.setFocusPainted(false);
        helpButton.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        helpButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                helpButtonActionPerformed(evt);
            }
        });
        sidePanel.add(helpButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 320, 175, 45));

        mainPanel.add(sidePanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 195, 650));

        titleLabel.setFont(new java.awt.Font("Serif", 1, 30)); // NOI18N
        titleLabel.setForeground(new java.awt.Color(57, 69, 46));
        titleLabel.setText("My Purchases");
        mainPanel.add(titleLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(225, 25, 550, 45));

        subtitleLabel.setForeground(new java.awt.Color(128, 128, 128));
        subtitleLabel.setText("View your purchased workout plans.");
        mainPanel.add(subtitleLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(225, 70, 550, 25));
        mainPanel.add(scroll, new org.netbeans.lib.awtextra.AbsoluteConstraints(225, 125, 555, 460));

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
private void helpButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_helpButtonActionPerformed
    new TraineeHelp(traineeId).setVisible(true);
    dispose();
}//GEN-LAST:event_helpButtonActionPerformed
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton accountButton;
    private javax.swing.JButton helpButton;
    private javax.swing.JLabel logo;
    private javax.swing.JButton logoutButton;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JScrollPane scroll;
    private javax.swing.JButton searchButton;
    private javax.swing.JLabel selectedLabel;
    private javax.swing.JSeparator separator;
    private javax.swing.JPanel sidePanel;
    private javax.swing.JLabel subtitleLabel;
    private javax.swing.JLabel titleLabel;
    // End of variables declaration//GEN-END:variables
}
