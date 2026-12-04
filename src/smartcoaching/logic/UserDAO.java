/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package smartcoaching.logic;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import smartcoaching.DBConnection;

public class UserDAO implements UserFinder {

    private static final String FIND_TRAINEE =
            "SELECT trainee_id AS id, name, email, password "
            + "FROM public.\"Trainee\" WHERE email = ?";

    private static final String FIND_COACH =
            "SELECT coach_id AS id, full_name AS name, email, password "
            + "FROM public.\"Coach\" WHERE email = ?";

    @Override
    public User findByEmail(String email) throws SQLException {
        try (Connection connection = DBConnection.getConnection()) {
            User trainee = findUser(connection, FIND_TRAINEE, email, "TRAINEE");

            if (trainee != null) {
                return trainee;
            }

            return findUser(connection, FIND_COACH, email, "COACH");
        }
    }

    private User findUser(Connection connection, String sql, String email, String role)
            throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, email);

            try (ResultSet result = statement.executeQuery()) {
                if (!result.next()) {
                    return null;
                }

                long databaseId = result.getLong("id");
                if (databaseId < Integer.MIN_VALUE || databaseId > Integer.MAX_VALUE) {
                    throw new SQLException("User ID is outside the range supported by User.");
                }

                return new User(
                        (int) databaseId,
                        result.getString("name"),
                        result.getString("email"),
                        result.getString("password"),
                        role
                );
            }
        }
    }
}