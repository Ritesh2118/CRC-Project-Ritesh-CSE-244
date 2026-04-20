import java.util.Scanner;

class AttendanceTracker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int students = sc.nextInt();

        System.out.print("Enter number of days: ");
        int days = sc.nextInt();

        int[][] attendance = new int[students][days];

        // Input
        System.out.println("\nEnter attendance (1=Present, 0=Absent):");
        for (int i = 0; i < students; i++) {
            System.out.println("Student " + (i + 1) + ":");
            for (int j = 0; j < days; j++) {
                attendance[i][j] = sc.nextInt();
            }
        }

        // Output
        System.out.println("\nAttendance Percentage:");
        for (int i = 0; i < students; i++) {
            int present = 0;

            for (int j = 0; j < days; j++) {
                if (attendance[i][j] == 1) {
                    present++;
                }
            }

            double percentage = (present * 100.0) / days;

            System.out.println("Student " + (i + 1) + " = " + percentage + "%");
        }
    }
}