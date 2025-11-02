

import java.util.*;

public class StudentOptimized {
    private final Map<String, Student> byEmail;
    private final Map<String, List<Student>> byGroup;
    private final Map<String, GroupStats> groupStats;
    private final TreeSet<Student> topByRating;

    private static class GroupStats {
        double totalRating;
        int count;

        double getAverage() {
            return count == 0 ? 0 : totalRating / count;
        }
    }

    public StudentOptimized(List<Student> students) {
        byEmail = new HashMap<>();
        byGroup = new HashMap<>();
        groupStats = new HashMap<>();

        // comparator for treeset (sorts by спадання)
        topByRating = new TreeSet<>((a, b) -> {
            int cmp = Float.compare(b.getRating(), a.getRating());
            if (cmp != 0) return cmp;
            return a.getEmail().compareTo(b.getEmail());
        });

        for (Student s : students) {
            byEmail.put(s.getEmail(), s);
            byGroup.computeIfAbsent(s.getGroup(), g -> new ArrayList<>()).add(s);
            topByRating.add(s);

            groupStats.computeIfAbsent(s.getGroup(), g -> new GroupStats());
            GroupStats gs = groupStats.get(s.getGroup());
            gs.totalRating += s.getRating();
            gs.count++;
        }
    }

    public List<Student> top100() {
        List<Student> result = new ArrayList<>();
        int count = 0;
        for (Student s : topByRating) {
            result.add(s);
            if (++count == 100) break;
        }
        return result;
    }

    public boolean updateRating(String email, float newRating) {
        Student s = byEmail.get(email);
        if (s == null) return false;

        topByRating.remove(s);

        GroupStats gs = groupStats.get(s.getGroup());
        gs.totalRating -= s.getRating();
        gs.totalRating += newRating;

        s.setRating(newRating);

        topByRating.add(s);

        return true;
    }

    public String bestGroup() {
        String bestGroup = null;
        double bestAvg = -1;

        for (var entry : groupStats.entrySet()) {
            double avg = entry.getValue().getAverage();
            if (avg > bestAvg) {
                bestAvg = avg;
                bestGroup = entry.getKey();
            }
        }
        return bestGroup;
    }
}
