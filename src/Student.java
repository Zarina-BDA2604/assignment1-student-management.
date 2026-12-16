public class Student {
    private String name;
    private int id;
    private String major;
    private double gpa;
    private int credits;
    public Student(String name,int id,String major){
        this.name=name;
        this.id=id;
        this.major=major;
        this.gpa=0.0;
        this.credits=0;
    }
public String getName(){
        return name;
}
public int getId(){
        return id;
}
public String getMajor(){
        return major;
}
public double getGpa(){
        return gpa;
}
public int getCredits(){
        return credits;
}
public void setName(String name){
        this.name=name;
    }
    public void setId(int id){
        this.id=id;
    }
    public void setMajor(String major){
        this.major=major;

    }
    public void setGpa(double gpa){
        if(gpa>=0.0 && gpa<=4.0) {
            this.gpa = gpa;
        }else{
            System.out.println("Inavalid GPA!");
        }
    }
    public void setCredits(int credits){
        this.credits=credits;
    }
    public void addCredits(int amount){
        this.credits+=amount;
    }
    public void updateGpa(double newGpa){
        this.gpa=newGpa;
    }
    public void displayInfo(){
        System.out.println("Student:"+name);
        System.out.println("ID:"+id);
        System.out.println("Major:"+major);
        System.out.println("GPA:"+gpa);
        System.out.println("Credits:"+credits);
    }
    public String toString (){
        return  "Student: " + name +
                ", ID: " + id +
                ", Major: " + major +
                ", GPA: " + gpa +
                ", Credits: " + credits;
    }
    public boolean isHonors(){
        return gpa>=3.67;
    }
}
