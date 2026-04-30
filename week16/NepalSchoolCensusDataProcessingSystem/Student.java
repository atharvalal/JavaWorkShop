package week16.NepalSchoolCensusDataProcessingSystem;

public class Student {
    private String name ;
    private int age;
    private String schoolName;
    private int grade;
    private String citizenship;
    private String phoneNumber;

    public Student(String name, int age, String schoolName, int grade, String citizenship, String phoneNumber) {
        this.name = name;
        this.age=age;
        this.schoolName=schoolName;
        this.grade=grade;
        this.citizenship=citizenship;
        this.phoneNumber=phoneNumber;

    }

    public String getName() {
        return this.name;
    }

    public int getAge() {
        return age;
    }

    public String getSchoolName() {
        return schoolName;
    }

    public int getGrade() {
        return grade;
    }

    public String getCitizenship() {
        return citizenship;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }
    public String getNameInitials(String name) {
        if (name == null) {
            return "";
        }
        String trimmed = name.trim();
        if (trimmed.isEmpty()) {
            return "";
        }

        String[] parts = trimmed.split("\\s+");
        StringBuilder initials = new StringBuilder();
        for (String part : parts) {
            if (!part.isEmpty()) {
                if (initials.length() > 0) {
                    initials.append('.');
                }
                initials.append(Character.toUpperCase(part.charAt(0)));
            }
        }
        return initials.toString();
    }
    public String toString() {
        return "Student [name=" + name + ", age=" + age + ", schoolName=" + schoolName + ", grade=" + grade
                + ", citizenship=" + citizenship + ", phoneNumber=" + phoneNumber + "]";
    }

}
