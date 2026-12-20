import java.util.Scanner;

public class Main {

    private static Scanner sc = new Scanner(System.in);

    private static VotingManager manager =
            new VotingManager();

    public static void main(String[] args) {

        loadSampleData();

        int choice;

        do {

            System.out.println("\n===== COLLEGE VOTING ENGINE =====");

            System.out.println("1. Admin Login");
            System.out.println("2. Student Login and Vote");
            System.out.println("3. View Candidates");
            System.out.println("4. Search Candidate (Linear Search)");
            System.out.println("5. View Election Results (Merge Sort)");
            System.out.println("6. View Admin Activity Stack");
            System.out.println("7. View Time and Space Complexity");
            System.out.println("8. Exit");

            System.out.print("Enter choice: ");

            choice = readInt();

            switch (choice) {

                case 1:
                    adminMenu();
                    break;

                case 2:
                    studentVoting();
                    break;

                case 3:
                    manager.displayCandidates();
                    break;

                case 4:
                    System.out.print("Enter candidate ID: ");
                    manager.searchCandidate(readInt());
                    break;

                case 5:
                    manager.showResults();
                    break;

                case 6:
                    manager.showActivities();
                    break;

                case 7:
                    manager.showComplexity();
                    break;

                case 8:
                    System.out.println(
                            "Thank you for using College Voting Engine."
                    );
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 8);
    }

    private static void loadSampleData() {

        manager.addStudent(new Student(101, "Arun"));
        manager.addStudent(new Student(102, "Priya"));
        manager.addStudent(new Student(103, "Kumar"));

        manager.addCandidate(
                new Candidate(201, "Arun", "President")
        );

        manager.addCandidate(
                new Candidate(202, "Priya", "President")
        );

        manager.addCandidate(
                new Candidate(203, "Kumar", "President")
        );
    }

    private static void adminMenu() {

        System.out.print("Admin username: ");
        String username = sc.nextLine();

        System.out.print("Admin password: ");
        String password = sc.nextLine();

        if (!username.equals("admin") ||
                !password.equals("admin123")) {

            System.out.println("Invalid admin credentials.");
            return;
        }

        int choice;

        do {

            System.out.println("\n===== ADMIN MENU =====");

            System.out.println("1. Add Student");
            System.out.println("2. Add Candidate");
            System.out.println("3. View Students");
            System.out.println("4. View Recent Activities");
            System.out.println("5. Back to Main Menu");

            System.out.print("Enter choice: ");

            choice = readInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter student ID: ");
                    int sid = readInt();

                    System.out.print("Enter student name: ");
                    String studentName = sc.nextLine();

                    manager.addStudent(
                            new Student(sid, studentName)
                    );

                    break;

                case 2:

                    System.out.print("Enter candidate ID: ");
                    int cid = readInt();

                    System.out.print("Enter candidate name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter position: ");
                    String position = sc.nextLine();

                    manager.addCandidate(
                            new Candidate(cid, name, position)
                    );

                    break;

                case 3:
                    manager.displayStudents();
                    break;

                case 4:
                    manager.showActivities();
                    break;

                case 5:
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 5);
    }

    private static void studentVoting() {

        System.out.print("Enter student ID: ");

        int id = readInt();

        Student student = manager.findStudent(id);

        if (student == null) {

            System.out.println(
                    "Student not registered. Contact admin."
            );

            return;
        }

        System.out.println("Welcome, " + student.getName() + "!");

        manager.displayCandidates();

        System.out.print("Enter candidate ID to vote: ");

        manager.castVote(id, readInt());
    }

    private static int readInt() {

        while (!sc.hasNextInt()) {

            System.out.print("Enter a valid number: ");

            sc.next();
        }

        int value = sc.nextInt();

        sc.nextLine();

        return value;
    }
}