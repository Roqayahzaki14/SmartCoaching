package smartcoaching.logic;

import java.sql.Connection;
import java.sql.PreparedStatement;
import smartcoaching.DBConnection;

public class Payment {

    public void openPayPal() throws Exception {
        java.awt.Desktop.getDesktop().browse(
            new java.net.URI("https://www.sandbox.paypal.com/"));
    }

    public boolean saveTestPurchase(int traineeId, long planId) throws Exception {
        String sql = "INSERT INTO public.\"Purchase\" "
                + "(trainee_id, plan_id, amount_paid, payment_status) "
                + "SELECT ?, plan_id, 0, 'demo' FROM public.\"Workout_Plan\" "
                + "WHERE plan_id=? AND status='published' "
                + "ON CONFLICT (trainee_id, plan_id) DO NOTHING";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, traineeId);
            ps.setLong(2, planId);
            return ps.executeUpdate() == 1;
        }
    }
}
