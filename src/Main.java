public class Main{
    public static void main(String[] srgs){
        Student s1 = new Student("Alina", 2605, "BDA");
        Student s2 = new Student("Akbota", 2609, "DTNP");
        Student s3 = new Student("Aisha", 2604, "CS");
        Student s4 = new Student("Alihan", 2605, "BDA");
        Student s5 = new Student("Bauzhan", 2611, "CS");
        Student s6 = new Student("Sanzhar", 2620, "IT");
        Student s7 = new Student("Danyal", 2608, "IT");
        s1.setGpa(3.5);
        s1.addCredits(30);
        s2.setGpa(3.9);
        s2.addCredits(45);
        s3.setGpa(3.0);
        s3.addCredits(25);
        s4.setGpa(3.7);
        s4.addCredits(60);
        s5.setGpa(3.2);
        s5.addCredits(35);
        s6.setGpa(2.9);
        s6.addCredits(20);
        s7.setGpa(1.5);
        s7.addCredits(15);
        Student[] students = {s1, s2, s3, s4, s5,s6,s7};
        Course course1 = new Course("Java Programming", "Mrs.Aidan", 8);
        for (int i = 0; i < students.length; i++) {
            course1.addStudent(students[i], i);
        }
        System.out.println("COURSE INFO");
        System.out.println(course1);
        System.out.println("Average GPA: " + course1.courseAverageGPA());
        System.out.println("Highest credit student: "
                + course1.highestCreditStudent());
        System.out.println("ALL STUDENTS");
        for (Student s : students) {
            System.out.println(s);
        }
        System.out.println("Top GPA student: " + getTopStudent(students));
        System.out.println("Honors students: " + countHonors(students));
        System.out.println("Total credits: " + totalCredits(students));
    }

    public static Student getTopStudent(Student[] arr) {
        Student top = null;
        for (Student s : arr) {
            if (s != null && (top == null ||
                    s.getGpa() > top.getGpa())) {
                top = s;
            }
        }
        return top;
    }
    public static int countHonors(Student[] arr) {
        int count = 0;
        for (Student s : arr) {
            if (s != null && s.isHonors()) {
                count++;
            }
        }
        return count;
    }
    public static int totalCredits(Student[] arr) {
        int total = 0;
        for (Student s : arr) {
            if (s != null) {
                total += s.getCredits();
            }
        }
        return total;
    }
}
