

import java.util.*;

public class StudentArray{
    private List<Student> students;

    public StudentArray(List<Student> students) {
        this.students = new ArrayList<>(students);
    }

    public List<Student> top100() {
        List<Student> sorted = new ArrayList<>(students);
        sorted.sort((a, b) -> Float.compare(b.getRating(), a.getRating()));
        return sorted.subList(0, Math.min(100, sorted.size()));
    }

    public boolean updateRating(String email, float newRating) {
        for (Student s : students) {
            if (s.getEmail().equalsIgnoreCase(email)) {
                s.setRating(newRating);
                return true;
            }
        }
        return false;
    }

    public String bestGroup() {
        if (students.isEmpty()) return null;

        Map<String, List<Float>> groupRatings = new HashMap<>();

        for (Student s : students) {
            groupRatings.putIfAbsent(s.getGroup(), new ArrayList<>());
            groupRatings.get(s.getGroup()).add(s.getRating());
        }

        String bestGroup = null;
        double bestAvg = -1;

        for (var entry : groupRatings.entrySet()) {
            double avg = entry.getValue().stream().mapToDouble(r -> r).average().orElse(0);
            if (avg > bestAvg) {
                bestAvg = avg;
                bestGroup = entry.getKey();
            }
        }

        return bestGroup;
    }
}
