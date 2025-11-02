
import java.io.*;
import java.util.*;

public class CSVReader {

    public static List<Student> readStudentsFromCSV(String filename) {
        List<Student> students = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            boolean isHeader = true;

            while ((line = br.readLine()) != null) {
                if (isHeader) {
                    isHeader = false;
                    continue;
                }

                String[] parts = line.split(",");
                if (parts.length < 9) continue;

                try {
                    String name = parts[0].trim();
                    String surname = parts[1].trim();
                    String email = parts[2].trim();
                    int birthYear = Integer.parseInt(parts[3].trim());
                    int birthMonth = Integer.parseInt(parts[4].trim());
                    int birthDay = Integer.parseInt(parts[5].trim());
                    String group = parts[6].trim();
                    float rating = Float.parseFloat(parts[7].trim());
                    String phone = parts[8].trim();

                    students.add(new Student(name, surname, email,
                            birthYear, birthMonth, birthDay,
                            group, rating, phone));
                } catch (Exception e) {
                    System.err.println("error reading line: " + line);
                }
            }

        } catch (IOException e) {
            System.err.println("unable to open file: " + filename);
        }

        System.out.println("read students: " + students.size());
        return students;
    }
}

