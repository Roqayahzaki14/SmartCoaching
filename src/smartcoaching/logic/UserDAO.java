package smartcoaching.logic;

import smartcoaching.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDAO implements UserFinder {

    @Override
    public User findByEmail(String email) throws Exception {

        String sql = "SELECT trainee_id AS id, name, email, password, "
                + "'TRAINEE' AS role FROM public.\"Trainee\" "
                + "WHERE LOWER(email) = LOWER(?) "
                + "UNION ALL "
                + "SELECT coach_id AS id, full_name AS name, email, password, "
                + "'COACH' AS role FROM public.\"Coach\" "
                + "WHERE LOWER(email) = LOWER(?)";

        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email.trim());
            ps.setString(2, email.trim());

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    User user = new User(
                            Math.toIntExact(rs.getLong("id")),
                            rs.getString("name"),
                            rs.getString("email"),
                            rs.getString("password"),
                            rs.getString("role")
                    );

                    if (rs.next()) {
                        return null;
                    }

                    return user;
                }
            }
        }

        return null;
    }
}
