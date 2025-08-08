package dbutil;

import java.sql.*;


public class DBUtil {

    private static Connection getConnection() throws SQLException {
        String url = "jdbc:postgresql://localhost:5432/library_system";
        String username = "postgres";
        String password = "9976";

        return DriverManager.getConnection(url, username, password);
    }

    public static boolean executeLine(String sql, Object... params) {
        try (
                Connection connection = getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
        ) {
            for (int i = 0; i < params.length; i++) {
                statement.setObject(i + 1, params[i]);
            }
            statement.execute();
            return true;
        } catch (Exception e) {
            System.out.println("SQL execution failed : " + e.getMessage());
            return false;
        }
    }

    public static ResultSet executeSelect(String sql, Object... params) {
        try (
                Connection connection = getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
        ) {
            for (int i = 0; i < params.length; i++) {
                statement.setObject(i + 1, params[i]);
            }
            return statement.executeQuery();
        } catch (Exception e) {
            System.out.println("SQL SELECT execution failed : " + e.getMessage());
            return null;
        }
    }











}