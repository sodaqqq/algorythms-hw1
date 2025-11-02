
import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Student> students = CSVReader.readStudentsFromCSV("/home/ostap/ucu/algorythms/algorythms-hw1/students.csv");

        int[] sizes = {100, 1000, 10_000};

        for (int size : sizes) {
            Tester.runTest("ArrayList", students, size);
            Tester.runTest("HashMap", students, size);
            Tester.runTest("Optimized", students, size);
        }

        // List<Student> copy1 = new ArrayList<>(students);
        // List<Student> copy2 = new ArrayList<>(students);

        // // built in sort
        // long start1 = System.nanoTime();
        // Sorter.sortStandard(copy1);                                      // uncomment this section
        // long end1 = System.nanoTime();                                   // to test sorting
        // double t1 = (end1 - start1) / 1e6;
        // System.out.printf("Standard sort time: %.3f ms%n", t1);

        // // bst
        // long start2 = System.nanoTime();
        // Sorter.sortBST(copy2);
        // long end2 = System.nanoTime();
        // double t2 = (end2 - start2) / 1e6;
        // System.out.printf("BST sort time: %.3f ms%n", t2);

        // Sorter.saveToCSV(copy1, "sorted_students.csv");
    }
}


