import java.util.ArrayList;

// Talaba: biriktirilgan fanlar va baholar
public class Student {
    String name;
    ArrayList<Subject> subjects = new ArrayList<>();
    ArrayList<Grade> grades = new ArrayList<>();

    Student(String name) {
        this.name = name;
    }

    // Fanga biriktirish
    void addSubject(Subject s) {
        subjects.add(s);
    }

    // Baho kiritish (faqat biriktirilgan fanga)
    void addGrade(Subject s, int score) {
        if (!subjects.contains(s)) {
            System.out.println(name + " " + s.name + " faniga biriktirilmagan!");
            return;
        }
        grades.add(new Grade(s, score));
    }

    // O'rtacha ball
    double average() {
        if (grades.isEmpty()) return 0;
        int sum = 0;
        for (Grade g : grades) {
            sum += g.score;
        }
        return (double) sum / grades.size();
    }
}
