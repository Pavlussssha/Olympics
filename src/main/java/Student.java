import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Student {

    private String name;
    private String surname;
    private String patronymic;
    private List<Integer> score;

    public Student(String name, String surname, String patronymic, List<Integer> score) {

        this.name = name;
        this.surname = surname;
        this.patronymic = patronymic;
        this.score = score;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public String getPatronymic() {
        return patronymic;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public void setPatronymic(String patronymic) {
        this.patronymic = patronymic;
    }

    public void setScore(List<Integer> score) {
        this.score = score;
    }

    public double getAverageScore() {
        if (score.isEmpty()) {
            return 0.0;
        }
        int sum = 0;

        for (Integer point : score) {
            sum += point;
        }
        return (double) sum / score.size();
    }

    public static void main(String[] args) {

        List<Student> students = new ArrayList<>();

        students.add(new Student("Иван", "Иванов", "Иванович",
                Arrays.asList(5, 4, 5, 5)));

        students.add(new Student("Петр", "Петров", "Петрович",
                Arrays.asList(4, 4, 3, 5)));

        students.add(new Student("Сидор", "Сидоров", "Сидорович",
                Arrays.asList(5, 5, 5, 5)));

        students.add(new Student("Александр", "Александров", "Александрович",
                Arrays.asList(9, 4, 7, 1)));


        Student.sortingStudents(students);
        Student.prizes(students);
    }

    public static void sortingStudents(List<Student> students) {
        if (students.isEmpty()) {
            System.out.println("Нет участников.");
            return;
        }
        students.sort((s1, s2) -> Double.compare(s2.getAverageScore(), s1.getAverageScore()));
    }


    public static void prizes(List<Student> students) {
        for (int s = 0; s < 3 && s < students.size(); s++) {
            Student st = students.get(s);
            System.out.println((s + 1) + " место " + " " + st.getSurname() + " " + st.getName() + " " + st.getPatronymic());
        }
    }
}

