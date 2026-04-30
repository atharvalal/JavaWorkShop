package week16.NepalSchoolCensusDataProcessingSystem;

public class CensusProcessor {
    // CensusProcessor.java

        public static Student[] parseCSV(String[] csvData) {
            Student[] students = new Student[csvData.length - 1];

            int j = 0;
            for (String row : java.util.Arrays.copyOfRange(csvData, 1, csvData.length)) {
                String[] fields = row.split(",");

                String name = fields[0].trim();
                int age = Integer.parseInt(fields[1].trim());
                String school = fields[2].trim();
                int grade = Integer.parseInt(fields[3].trim());
                String citizenship = fields[4].trim();
                String phone = fields[5].trim();

                students[j++] = new Student(name, age, school, grade, citizenship, phone);
            }

            return students;

        }
        public static void findBySchool(Student[] students, String school){
            if (students == null || school == null) {
                return;
            }

            for (Student s : students) {
                if (s != null && s.getSchoolName() != null && s.getSchoolName().equalsIgnoreCase(school)) {
                    System.out.println(s);
                }
            }

    }


}



