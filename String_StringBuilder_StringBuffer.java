
public class String_StringBuilder_StringBuffer {

    public static void main(String[] args) {

        // 1. String example
        String str = "Attendance";

        str.concat(" Report");

        System.out.println("String: " + str);

        // 2. StringBuilder example
        StringBuilder sb =
            new StringBuilder("Attendance");

        sb.append(" Report");

        System.out.println("StringBuilder: " + sb);

        // 3. StringBuffer example
        StringBuffer sf =
            new StringBuffer("Attendance");

        sf.append(" Report");

        System.out.println("StringBuffer: " + sf);
    }
}
