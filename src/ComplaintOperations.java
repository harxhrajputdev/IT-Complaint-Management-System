import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class ComplaintOperations {
    private static String formatComplaintId(int complaintId) {

        return String.format("CM%03d", complaintId);
    }
    public static void addComplaint(Scanner sc) {

        System.out.println();
        System.out.println("===== ADD NEW COMPLAINT =====");

        System.out.print("Enter employee name: ");
        String employeeName = sc.nextLine();

        System.out.print("Enter employee email: ");
        String employeeEmail = sc.nextLine();

        System.out.println();
        System.out.println("Select Issue Type:");
        System.out.println("1. Laptop Issue");
        System.out.println("2. Internet Issue");
        System.out.println("3. Software Issue");
        System.out.println("4. Printer Issue");

        System.out.print("Enter issue choice: ");
        int issueChoice = sc.nextInt();
        sc.nextLine();

        String issueType;

        switch (issueChoice) {

            case 1:
                issueType = "Laptop Issue";
                break;

            case 2:
                issueType = "Internet Issue";
                break;

            case 3:
                issueType = "Software Issue";
                break;

            case 4:
                issueType = "Printer Issue";
                break;

            default:
                System.out.println("Invalid issue choice!");
                return;
        }

        System.out.print("Enter complaint description: ");
        String description = sc.nextLine();

        String query =
                "INSERT INTO complaints " +
                        "(employee_name, employee_email, issue_type, description) " +
                        "VALUES (?, ?, ?, ?)";

        Connection connection = DBConnection.getConnection();

        if (connection == null) {
            System.out.println("Database connection failed!");
            return;
        }

        try {

            PreparedStatement preparedStatement =
                    connection.prepareStatement(
                            query,
                            Statement.RETURN_GENERATED_KEYS
                    );

            preparedStatement.setString(1, employeeName);
            preparedStatement.setString(2, employeeEmail);
            preparedStatement.setString(3, issueType);
            preparedStatement.setString(4, description);

            int rowsAffected = preparedStatement.executeUpdate();

            if (rowsAffected > 0) {

                ResultSet generatedKeys =
                        preparedStatement.getGeneratedKeys();

                if (generatedKeys.next()) {

                    int complaintId = generatedKeys.getInt(1);

                    System.out.println();
                    System.out.println("Complaint added successfully!");
                    System.out.println(
                            "Complaint ID: " +
                                    formatComplaintId(complaintId)
                    );
                    System.out.println("Status: Pending");
                }

                generatedKeys.close();

            } else {

                System.out.println("Complaint could not be added.");
            }

            preparedStatement.close();
            connection.close();

        } catch (SQLException e) {

            System.out.println(
                    "Error occurred while adding complaint!"
            );
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void viewComplaints() {

        String query = "SELECT * FROM complaints";

        Connection connection = DBConnection.getConnection();

        if (connection == null) {
            System.out.println("Database connection failed!");
            return;
        }

        try {

            PreparedStatement preparedStatement =
                    connection.prepareStatement(query);

            ResultSet resultSet = preparedStatement.executeQuery();

            System.out.println();
            System.out.println("=============== ALL COMPLAINTS ===============");

            boolean complaintFound = false;

            while (resultSet.next()) {

                complaintFound = true;

                int complaintId = resultSet.getInt("complaint_id");
                String complaintCode = formatComplaintId(complaintId);

                System.out.println("-----------------------------------------------");
                System.out.println("Complaint ID   : " + complaintCode);
                System.out.println("Employee Name  : " +
                        resultSet.getString("employee_name"));
                System.out.println("Employee Email : " +
                        resultSet.getString("employee_email"));
                System.out.println("Issue Type     : " +
                        resultSet.getString("issue_type"));
                System.out.println("Description    : " +
                        resultSet.getString("description"));
                System.out.println("Status         : " +
                        resultSet.getString("status"));
                System.out.println("Created At     : " +
                        resultSet.getTimestamp("created_at"));
            }

            if (!complaintFound) {
                System.out.println("No complaints found.");
            }

            System.out.println("-----------------------------------------------");

            resultSet.close();
            preparedStatement.close();
            connection.close();

        } catch (SQLException e) {

            System.out.println("Error occurred while viewing complaints!");
            System.out.println("Error: " + e.getMessage());
        }
    }
    public static void searchComplaint(Scanner sc) {

        System.out.println();
        System.out.println("===== SEARCH COMPLAINT =====");

        System.out.print("Enter complaint ID (Example: CM001): ");
        String complaintCode = sc.nextLine().trim().toUpperCase();

        if (!complaintCode.matches("CM\\d{3,}")) {
            System.out.println("Invalid complaint ID! Please use format CM001.");
            return;
        }

        int complaintId;

        try {

            complaintId = Integer.parseInt(complaintCode.substring(2));

        } catch (NumberFormatException e) {

            System.out.println("Invalid complaint ID!");
            return;
        }

        String query =
                "SELECT * FROM complaints WHERE complaint_id = ?";

        Connection connection = DBConnection.getConnection();

        if (connection == null) {
            System.out.println("Database connection failed!");
            return;
        }

        try {

            PreparedStatement preparedStatement =
                    connection.prepareStatement(query);

            preparedStatement.setInt(1, complaintId);

            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {

                System.out.println();
                System.out.println("===== COMPLAINT FOUND =====");

                System.out.println("Complaint ID   : " +
                        formatComplaintId(
                                resultSet.getInt("complaint_id")
                        ));

                System.out.println("Employee Name  : " +
                        resultSet.getString("employee_name"));

                System.out.println("Employee Email : " +
                        resultSet.getString("employee_email"));

                System.out.println("Issue Type     : " +
                        resultSet.getString("issue_type"));

                System.out.println("Description    : " +
                        resultSet.getString("description"));

                System.out.println("Status         : " +
                        resultSet.getString("status"));

                System.out.println("Created At     : " +
                        resultSet.getTimestamp("created_at"));

            } else {

                System.out.println(
                        "Complaint ID " + complaintCode + " not found."
                );
            }

            resultSet.close();
            preparedStatement.close();
            connection.close();

        } catch (SQLException e) {

            System.out.println(
                    "Error occurred while searching complaint!"
            );

            System.out.println("Error: " + e.getMessage());
        }
    }
    public static void updateComplaintStatus(Scanner sc) {

        System.out.println();
        System.out.println("===== UPDATE COMPLAINT STATUS =====");

        System.out.print("Enter complaint ID (Example: CM001): ");
        String complaintCode = sc.nextLine().trim().toUpperCase();

        if (!complaintCode.matches("CM\\d{3,}")) {
            System.out.println(
                    "Invalid complaint ID! Please use format CM001."
            );
            return;
        }

        int complaintId;

        try {
            complaintId =
                    Integer.parseInt(complaintCode.substring(2));
        } catch (NumberFormatException e) {
            System.out.println("Invalid complaint ID!");
            return;
        }

        System.out.println();
        System.out.println("Select New Status:");
        System.out.println("1. Pending");
        System.out.println("2. In Progress");
        System.out.println("3. Resolved");

        System.out.print("Enter status choice: ");
        int statusChoice = sc.nextInt();
        sc.nextLine();

        String newStatus;

        switch (statusChoice) {

            case 1:
                newStatus = "Pending";
                break;

            case 2:
                newStatus = "In Progress";
                break;

            case 3:
                newStatus = "Resolved";
                break;

            default:
                System.out.println("Invalid status choice!");
                return;
        }

        String query =
                "UPDATE complaints SET status = ? " +
                        "WHERE complaint_id = ?";

        Connection connection = DBConnection.getConnection();

        if (connection == null) {
            System.out.println("Database connection failed!");
            return;
        }

        try {

            PreparedStatement preparedStatement =
                    connection.prepareStatement(query);

            preparedStatement.setString(1, newStatus);
            preparedStatement.setInt(2, complaintId);

            int rowsAffected =
                    preparedStatement.executeUpdate();

            if (rowsAffected > 0) {

                System.out.println();
                System.out.println(
                        "Complaint status updated successfully!"
                );
                System.out.println(
                        "Complaint ID: " + complaintCode
                );
                System.out.println(
                        "New Status: " + newStatus
                );

            } else {

                System.out.println(
                        "Complaint ID " + complaintCode +
                                " not found."
                );
            }

            preparedStatement.close();
            connection.close();

        } catch (SQLException e) {

            System.out.println(
                    "Error occurred while updating complaint status!"
            );
            System.out.println("Error: " + e.getMessage());
        }
    }
    public static void deleteComplaint(Scanner sc) {

        System.out.println();
        System.out.println("===== DELETE COMPLAINT =====");

        System.out.print("Enter complaint ID (Example: CM001): ");
        String complaintCode = sc.nextLine().trim().toUpperCase();

        if (!complaintCode.matches("CM\\d{3,}")) {
            System.out.println(
                    "Invalid complaint ID! Please use format CM001."
            );
            return;
        }

        int complaintId;

        try {

            complaintId =
                    Integer.parseInt(complaintCode.substring(2));

        } catch (NumberFormatException e) {

            System.out.println("Invalid complaint ID!");
            return;
        }

        String query =
                "DELETE FROM complaints WHERE complaint_id = ?";

        Connection connection = DBConnection.getConnection();

        if (connection == null) {
            System.out.println("Database connection failed!");
            return;
        }

        try {

            PreparedStatement preparedStatement =
                    connection.prepareStatement(query);

            preparedStatement.setInt(1, complaintId);

            int rowsAffected =
                    preparedStatement.executeUpdate();

            if (rowsAffected > 0) {

                System.out.println();
                System.out.println(
                        "Complaint " + complaintCode +
                                " deleted successfully!"
                );

            } else {

                System.out.println(
                        "Complaint ID " + complaintCode +
                                " not found."
                );
            }

            preparedStatement.close();
            connection.close();

        } catch (SQLException e) {

            System.out.println(
                    "Error occurred while deleting complaint!"
            );

            System.out.println("Error: " + e.getMessage());
        }
    }
    public static void viewComplaintSummary() {

        String query =
                "SELECT COUNT(*) AS total, " +
                        "SUM(CASE WHEN status = 'Pending' THEN 1 ELSE 0 END) AS pending, " +
                        "SUM(CASE WHEN status = 'In Progress' THEN 1 ELSE 0 END) AS in_progress, " +
                        "SUM(CASE WHEN status = 'Resolved' THEN 1 ELSE 0 END) AS resolved " +
                        "FROM complaints";

        Connection connection = DBConnection.getConnection();

        if (connection == null) {
            System.out.println("Database connection failed!");
            return;
        }

        try {

            PreparedStatement preparedStatement =
                    connection.prepareStatement(query);

            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {

                System.out.println();
                System.out.println("===== COMPLAINT SUMMARY =====");
                System.out.println("Total Complaints   : " +
                        resultSet.getInt("total"));

                System.out.println("Pending            : " +
                        resultSet.getInt("pending"));

                System.out.println("In Progress        : " +
                        resultSet.getInt("in_progress"));

                System.out.println("Resolved           : " +
                        resultSet.getInt("resolved"));
            }

            resultSet.close();
            preparedStatement.close();
            connection.close();

        } catch (SQLException e) {

            System.out.println("Error occurred while loading summary!");
            System.out.println("Error: " + e.getMessage());
        }
    }
}