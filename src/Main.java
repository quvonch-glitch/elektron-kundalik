import java.util.ArrayList;

// Universitet elektron kundalik tizimi
// Talaba: Suyunov Quvonch, DI-223 guruh
public class Main {
    public static void main(String[] args) {
        Subject math = new Subject("Matematika");
        Subject java = new Subject("Java");
        Subject eng = new Subject("Ingliz tili");

        Student s1 = new Student("Aziz");
        Student s2 = new Student("Nilufar");
        Student s3 = new Student("Bekzod");

        // 1. Fanlarga biriktirish
        s1.addSubject(math); s1.addSubject(java);
        s2.addSubject(math); s2.addSubject(java); s2.addSubject(eng);
        s3.addSubject(java); s3.addSubject(eng);

        // 2. Baholarni kiritish
        s1.addGrade(math, 78); s1.addGrade(java, 85);
        s2.addGrade(math, 92); s2.addGrade(java, 88); s2.addGrade(eng, 95);
        s3.addGrade(java, 70); s3.addGrade(eng, 64);
        s3.addGrade(math, 90);   // biriktirilmagan fan

        // 3. Har bir talabaning baholari va o'rtacha balli
        ArrayList<Student> list = new ArrayList<>();
        list.add(s1); list.add(s2); list.add(s3);

        System.out.println("\n--- Baholar ---");
        for (Student s : list) {
            System.out.print(s.name + ": ");
            for (Grade g : s.grades) {
                System.out.print(g.subject.name + "=" + g.score + "  ");
            }
            System.out.printf("| o'rtacha: %.1f%n", s.average());
        }

        // 4. Reyting (o'rtacha ball bo'yicha kamayish tartibida)
        list.sort((a, b) -> Double.compare(b.average(), a.average()));
        System.out.println("\n--- Reyting ---");
        for (int i = 0; i < list.size(); i++) {
            System.out.printf("%d. %-8s %.1f%n", i + 1, list.get(i).name, list.get(i).average());
        }
    }
}
