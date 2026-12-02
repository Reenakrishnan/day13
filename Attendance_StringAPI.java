
public class Attendance_StringAPI {
    public static void main(String[] args) {

        String[] names = {
            " Asha ",
            " Rahul ",
            " Priya "
        };

        int[] present = {9, 7, 10};
        int totalDays = 10;

        String line = "-".repeat(48);

        String header = String.format(
            "%-10s %-12s %-10s",
            "ID", "NAME", "ATTENDANCE"
        );

        String[] rows = new String[names.length];

        for (int i = 0; i < names.length; i++) {

            String name = names[i].strip();

            double percentage =
                (present[i] * 100.0) / totalDays;

            String id = String.valueOf(101 + i);

            String shortName = name.substring(
                0, Math.min(5, name.length())
            );

            rows[i] = String.format(
                "%-10s %-12s %.2f%%",
                id, name, percentage
            );
        }

        String report = String.join("\n", rows);

        System.out.println("ATTENDANCE REPORT");
        System.out.println(line);
        System.out.println(header);
        System.out.println(line);
        System.out.println(report);
        System.out.println(line);
        System.out.println("Total Working Days: " + totalDays);
    }
}
