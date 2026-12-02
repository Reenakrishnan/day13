
record AttendanceRecord(
    int learnerId,
    String learnerName,
    String date,
    String status
) {
}

public class ImmutableAttendanceRecord {

    public static void main(String[] args) {

        // Creating an AttendanceRecord object
        AttendanceRecord a1 = new AttendanceRecord(
            101,
            "Asha",
            "2024-03-01",
            "Present"
        );

        // Displaying attendance details
        System.out.println("Attendance Details");
        System.out.println("-------------------------");

        System.out.println("Learner ID: " + a1.learnerId());
        System.out.println("Learner Name: " + a1.learnerName());
        System.out.println("Date: " + a1.date());
        System.out.println("Status: " + a1.status());

        // Displaying the complete record
        System.out.println("-------------------------");
        System.out.println("Complete Record:");
        System.out.println(a1);
    }
}
