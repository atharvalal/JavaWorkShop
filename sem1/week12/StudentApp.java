package sem1.week12;

import java.util.ArrayList;
import java.util.Iterator;

public class StudentApp {
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();
        Student s1= new Student("Atharva",9848751181L,"AI");
        Student s2= new Student("Bob",9848751182L,"BBA");
        Student s3 = new Student("David",9848751183L,"Multimdeia");
        students.add(s1);
        students.add(s2);
        students.add(s3);
        Iterator<Student> iterator = students.iterator();

        while(iterator.hasNext()) {
            Student name= iterator.next();
            int index=students.indexOf(name);
            if(index==2){
                iterator.remove();

            }
        }
        for(Student student: students) {
            System.out.println(student);
        }
        System.out.println(" ");

        Student s4= new Student("Aavaya",9848751183L,"BBA");
        students.add(0,s4);
        for(Student student: students) {
            if(student.getName().equals("Bob")){
                student.setGroup("L1N2");
            }
        }
        for (Student student: students) {
            if(student.getName().equals("Atharva")){
                student.setName("Ayush");
            }
        }
        for(Student student: students) {
            System.out.println(student);
        }



    }
}
