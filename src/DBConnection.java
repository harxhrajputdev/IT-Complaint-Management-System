import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBConnection {

    public static Connection getConnection() {

        Properties properties = new Properties();

        try {

            FileInputStream fileInputStream =
                    new FileInputStream("db.properties");

            properties.load(fileInputStream);

            String url = properties.getProperty("db.url");
            String user = properties.getProperty("db.user");
            String password = properties.getProperty("db.password");

            fileInputStream.close();

            return DriverManager.getConnection(
                    url,
                    user,
                    password
            );

        } catch (IOException e) {

            System.out.println("db.properties file not found!");
            System.out.println("Error: " + e.getMessage());

        } catch (SQLException e) {

            System.out.println("Database connection failed!");
            System.out.println("Error: " + e.getMessage());
        }

        return null;
    }

    public static void main(String[] args) {

        Connection connection = getConnection();

        if (connection != null) {

            System.out.println("Database connected successfully!");

            try {
                connection.close();
            } catch (SQLException e) {
                System.out.println("Connection close error!");
            }

        } else {

            System.out.println("Database could not be connected.");
        }
    }
}