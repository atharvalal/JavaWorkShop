package sem1.week12;

public class Student {
    private String name;
    private long phone;
    private String group;
    public Student(String name, long phone, String group) {
        this.name = name;
        this.phone = phone;
        this.group = group;
    }
    public String getName() {
        return name;
    }
    public long getPhone() {
        return phone;
    }
    public String getGroup() {
        return group;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setPhone(long phone) {
        this.phone = phone;
    }
    public void setGroup(String group) {
        this.group = group;
    }
    public String toString() {
        return " [name=" + name + ", phone=" + phone + ", group=" + group + "]";
    }
}
