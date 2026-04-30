package week16.NepalSchoolCensusDataProcessingSystem;

import static week16.NepalSchoolCensusDataProcessingSystem.CensusProcessor.parseCSV;
import static week16.NepalSchoolCensusDataProcessingSystem.Validation.validateCitizenship;
import static week16.NepalSchoolCensusDataProcessingSystem.Validation.validateNumber;

public class main {
    public static void main(String[] args) {
        Student s1 = new Student("Atharva Lal Shrestha", 20, "Rosebud", 10, "01-12-2398", "1234567890");
        System.out.println(s1.getNameInitials(s1.getName()));
        System.out.println(s1.toString());
        String[] csvData = {
                "Name,Age,School,Grade,Citizenship,Phone",
                "Ram Bahadur Thapa,18,Itahari Int. College,12,01-0012395,9841234567",
                "Sita Kumari Rai,17,Itahari Int. College,11,01-0054021,9807654321",
                "Hari Prasad Sharma,19,ICK College,12,02-0098765,9812345678",
                "Gita Devi Tamang,16,ICP College,10,03-0011111,9800000000",
                "Bikash Kumar Limbu,18,Itahari Int. College,12,01-0077777,9841111111",
                "Anita Rai,17,ICK College,11,04-002222,981234",
                "Deepak Shah,20,ICP College,12,01-00ABCDE,9867890123"
        };

        Student[] students = parseCSV(csvData);

        // Print all students using a loop
        for (Student s : students) {
            System.out.println(s);
        }
        System.out.println(validateCitizenship(students[1].getCitizenship()));
        System.out.println(validateNumber(students[1].getPhoneNumber()));
        CensusProcessor.findBySchool(students, "Itahari Int. College");

    }
}
