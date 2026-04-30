package week17.StudentCardPreviewSystem;

public class Student {
    private String studentId;
    private String name;
    private String course;
    
    public Student(String studentId, String name, String course) {
        this.studentId = studentId;
        this.name = name;
        this.course = course;
    }
    
    public String getStudentId() {
        return studentId;
    }
    
    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getCourse() {
        return course;
    }
    
    public void setCourse(String course) {
        this.course = course;
    }
    
    public String getFormattedInfo() {
        return "<html><body style='text-align:center;'><h2>Student Card</h2>" +
               "<p>ID: " + studentId + "</p>" +
               "<p>Name: " + name + "</p>" +
               "<p>Course: " + course + "</p></body></html>";
    }
}
