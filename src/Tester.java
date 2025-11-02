
import java.util.*;

public class Tester {

    private static final int A = 5;
    private static final int B = 10;
    private static final int C = 50;
    private static final Random rand = new Random();

    public static void runTest(String label, List<Student> students, int datasetSize) {
        System.out.println("\n=== Test: " + label + " | N = " + datasetSize + " ===");

        List<Student> dataset = students.subList(0, Math.min(datasetSize, students.size()));

        Runtime runtime = Runtime.getRuntime();
        System.gc();
        long beforeUsedMem = runtime.totalMemory() - runtime.freeMemory();

        Object db = switch (label) {
            case "ArrayList" -> new StudentArray(dataset);
            case "HashMap" -> new StudentHashMap(dataset);
            case "Optimized" -> new StudentOptimized(dataset);
            default -> throw new IllegalArgumentException("Unknown DB type: " + label);
        };

        System.gc();
        long afterUsedMem = runtime.totalMemory() - runtime.freeMemory();
        double usedMB = (afterUsedMem - beforeUsedMem) / (1024.0 * 1024.0);

        List<Integer> ops = new ArrayList<>();
        for (int i = 0; i < A; i++) ops.add(1);
        for (int i = 0; i < B; i++) ops.add(2);
        for (int i = 0; i < C; i++) ops.add(3);

        long start = System.nanoTime();
        long durationNs = 10_000_000_000L; // 10 секунд
        long count = 0;

        while (System.nanoTime() - start < durationNs) {
            Collections.shuffle(ops);
            for (int op : ops) {
                if (System.nanoTime() - start >= durationNs) break;

                switch (op) {
                    case 1 -> {
                        if (db instanceof StudentArray d) d.top100();
                        else if (db instanceof StudentHashMap d) d.top100();
                        else if (db instanceof StudentOptimized d) d.top100();
                    }
                    case 2 -> {
                        Student random = dataset.get(rand.nextInt(dataset.size()));
                        float newRating = rand.nextFloat() * 100;
                        if (db instanceof StudentArray d) d.updateRating(random.getEmail(), newRating);
                        else if (db instanceof StudentHashMap d) d.updateRating(random.getEmail(), newRating);
                        else if (db instanceof StudentOptimized d) d.updateRating(random.getEmail(), newRating);
                    }
                    case 3 -> {
                        if (db instanceof StudentArray d) d.bestGroup();
                        else if (db instanceof StudentHashMap d) d.bestGroup();
                        else if (db instanceof StudentOptimized d) d.bestGroup();
                    }
                }
                count++;
            }
        }

        double seconds = (System.nanoTime() - start) / 1e9;
        System.out.printf("%,d operations in %.2f sec | Memory used: %.2f MB%n",
                count, seconds, usedMB);
    }
}
