
import java.time.LocalDate;

public class AttendanceValidation {

    public static void main(String[] args) {

        String[] records = {
            "101|Asha|2024-03-01|P",
            "102|Rahul|2024-03-01|A",
            "103|Priya|2024-03-02|P",
            "104|John|wrong-date|P",
            "105|Kiran|2024-03-03|X",
            "106|Sam"
        };

        for (String record : records) {

            try {

                // Split the record using pipe symbol
                String[] data = record.split("\\|", -1);

                // Check number of fields
                if (data.length != 4) {
                    throw new IllegalArgumentException(
                        "Incorrect number of fields"
                    );
                }

                // Read learner details
                int id = Integer.parseInt(data[0].trim());

                String name = data[1].trim();

                LocalDate date =
                    LocalDate.parse(data[2].trim());

                String status = data[3].trim();

                // Validate ID and name
                if (id <= 0 || name.isEmpty()) {
                    throw new IllegalArgumentException(
                        "Invalid ID or name"
                    );
                }

                // Validate attendance status
                if (!status.equals("P") &&
                    !status.equals("A")) {

                    throw new IllegalArgumentException(
                        "Invalid attendance status"
                    );
                }

                // Display valid record
                System.out.println(
                    "Valid Record: " + id + " " +
                    name + " " + date + " " + status
                );

            } catch (Exception e) {

                // Display invalid record
                System.out.println(
                    "Malformed Record: " + record +
                    " - " + e.getMessage()
                );
            }
        }
    }
}
