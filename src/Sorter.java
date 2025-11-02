
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.Collator;
import java.util.*;

public class Sorter {

    public static void sortStandard(List<Student> students) {
        Collator collator = Collator.getInstance(Locale.of("uk", "UA"));
        students.sort((a, b) -> {
            int cmp = collator.compare(a.getName(), b.getName());
            if (cmp != 0) return cmp;
            return collator.compare(a.getSurname(), b.getSurname());
        });
    }

    private static class BSTNode {
        Student value;
        BSTNode left, right;
        BSTNode(Student value) { this.value = value; }
    }

    private static final Collator collator = Collator.getInstance(Locale.of("uk", "UA"));

    private static int compareStudents(Student a, Student b) {
        int nameCmp = collator.compare(a.getName(), b.getName());
        if (nameCmp != 0) return nameCmp;
        return collator.compare(a.getSurname(), b.getSurname());
    }

    private static BSTNode insert(BSTNode root, Student s) {
        if (root == null) return new BSTNode(s);
        int cmp = compareStudents(s, root.value);
        if (cmp < 0) root.left = insert(root.left, s);
        else root.right = insert(root.right, s);
        return root;
    }

    private static void inOrder(BSTNode root, List<Student> result) {
        if (root == null) return;
        inOrder(root.left, result);
        result.add(root.value);
        inOrder(root.right, result);
    }

    public static void sortBST(List<Student> students) {
        BSTNode root = null;
        for (Student s : students) {
            root = insert(root, s);
        }
        students.clear();
        inOrder(root, students);
    }

    public static void saveToCSV(List<Student> students, String filename) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(filename))) {
            pw.println("m_name,m_surname,m_email,m_birth_year,m_birth_month,m_birth_day,m_group,m_rating,m_phone_number");
            for (Student s : students) {
                pw.printf("%s,%s,%s,%d,%d,%d,%s,%.2f,%s%n",
                        s.getName(), s.getSurname(), s.getEmail(),
                        s.getBirthYear(), s.getBirthMonth(), s.getBirthDay(),
                        s.getGroup(), s.getRating(), s.getPhoneNumber());
            }
            System.out.println("Saved sorted data to " + filename);
        } catch (IOException e) {
            System.err.println("Error writing file: " + e.getMessage());
        }
    }
}
