

import java.util.*;

public class StudentHashMap{
    private Map<String, Student> byEmail;
    private Map<String, List<Student>> byGroup;
    private PriorityQueue<Student> topRatings;

    public StudentHashMap(List<Student> students) {
        byEmail = new HashMap<>();
        byGroup = new HashMap<>();

        for (Student s : students) {
            byEmail.put(s.getEmail(), s);
            byGroup.computeIfAbsent(s.getGroup(), g -> new ArrayList<>()).add(s);
        }

        // prioruty queue (max is on top)
        topRatings = new PriorityQueue<>((a, b) -> Float.compare(b.getRating(), a.getRating()));
        topRatings.addAll(students);
    }

    public List<Student> top100() {
        List<Student> result = new ArrayList<>();
        Iterator<Student> it = topRatings.iterator();
        while (it.hasNext() && result.size() < 100) {
            result.add(it.next());
        }
        result.sort((a, b) -> Float.compare(b.getRating(), a.getRating()));
        return result;
    }

    public boolean updateRating(String email, float newRating) {
        Student s = byEmail.get(email);
        if (s == null) return false;

        s.setRating(newRating);

        topRatings.remove(s);
        topRatings.add(s);

        return true;
    }

    public String bestGroup() {
        String bestGroup = null;
        double bestAvg = -1.0;

        for (var entry : byGroup.entrySet()) {
            List<Student> list = entry.getValue();
            double avg = list.stream().mapToDouble(Student::getRating).average().orElse(0);
            if (avg > bestAvg) {
                bestAvg = avg;
                bestGroup = entry.getKey();
            }
        }
        return bestGroup;
    }
}

