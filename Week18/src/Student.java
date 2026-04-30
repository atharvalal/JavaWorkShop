import java.util.ArrayList;

public class Student {
    private int id;
    private String name, gender, course;
    
    public static ArrayList<Student> studentList = new ArrayList<>();
    
    public Student(int id, String name, String gender, String course) {
        this.id = id;
        this.name = name;
        this.gender = gender;
        this.course = course;
    }
    
    public int getId() { return id; }
    public String getName() { return name; }
    public String getGender() { return gender; }
    public String getCourse() { return course; }
    
    public static boolean addStudent(Student s) {
        for (Student existing : studentList) {
            if (existing.getId() == s.getId()) return false;
        }
        studentList.add(s);
        return true;
    }
}