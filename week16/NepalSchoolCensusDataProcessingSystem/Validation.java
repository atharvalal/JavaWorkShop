package week16.NepalSchoolCensusDataProcessingSystem;

public abstract class Validation {
    public static boolean validateName(String name){
        return name.matches("^[a-zA-Z ]+$");
    }
    public static boolean validateNumber(String phoneNumber){
        return phoneNumber.matches("^9[7,8]\\d{8}$");
    }
    public static boolean validateCitizenship(String citizenship){
        return citizenship.matches("\\d{2}-\\d{7}");
    }
}
