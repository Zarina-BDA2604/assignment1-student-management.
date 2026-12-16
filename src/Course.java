public class Course {
    private String courseName;
    private String instructor;
    private final Student[] students;

    public Course(String courseName, String instructor, int maxStudents) {
        this.courseName = courseName;
        this.instructor = instructor;
        this.students = new Student[maxStudents];
    }

    public void addStudent(Student s ,int index) {
        if (index >= 0 && index < students.length) {
            students[index] = s;
        } else {
            System.out.println("Invalid index!");
        }
    }

    public double courseAverageGPA() {
        double total = 0;
        int count = 0;
        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                total += students[i].getGpa();
                count++;
            }
        }
        if(count==0){
            return 0.0;
        }
        return total/count;
    }
    public Student highestCreditStudent() {
        Student highest = null;
        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                if (highest == null || students[i].getCredits() > highest.getCredits()) {
                    highest = students[i];
                }
            }
        }
        return highest;
    }
    public String toString(){
        int count=0;
        for(int i=0;i<students.length;i++){
            if(students[i]!=null){
                count++;
            }
        }
        return "Course: " + courseName +
                ", Instructor: " + instructor +
                ", Students enrolled: " + count +
                ", Average GPA: " + courseAverageGPA();
    }
}
