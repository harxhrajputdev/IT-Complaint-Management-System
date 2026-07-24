import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;

        do {

            System.out.println();
            System.out.println("======================================");
            System.out.println("   IT COMPLAINT MANAGEMENT SYSTEM");
            System.out.println("======================================");
            System.out.println("1. Add Complaint");
            System.out.println("2. View All Complaints");
            System.out.println("3. Search Complaint");
            System.out.println("4. Update Complaint Status");
            System.out.println("5. Delete Complaint");
            System.out.println("6. Complaint Summary");
            System.out.println("7. Exit");
            System.out.println("======================================");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();


            switch (choice) {

                case 1:
                    ComplaintOperations.addComplaint(sc);
                    break;
                case 2:
                    ComplaintOperations.viewComplaints();
                    break;

                case 3:
                    ComplaintOperations.searchComplaint(sc);
                    break;

                case 4:
                    ComplaintOperations.updateComplaintStatus(sc);
                    break;

                case 5:
                    ComplaintOperations.deleteComplaint(sc);
                    break;

                case 6:
                    ComplaintOperations.viewComplaintSummary();
                    break;

                case 7:
                    System.out.println("Thank you! Program closed.");
                    break;

                default:
                    System.out.println("Invalid choice! Please enter 1 to 7.");
            }

        } while (choice != 7);

        sc.close();
    }
}