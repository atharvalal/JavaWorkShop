package week16;

public class Validation {
    public static boolean validateEmail(String email){
        return email.matches("^\\w+(?:\\.[\\w+&*-]+)*@(?:[\\w-]+\\.)+[A-Za-z]{2,7}$");
    }
    public static boolean validatePhone(String phone){
        return phone.matches("9[7,8]\\d{8}");
    }
    public static boolean validateName(String name){
        return name.matches("^[a-zA-Z ]+$");
    }
    public static boolean validatePassword(String password){
        return password.matches("^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=])(?=\\S+$).{8,}$");
    }
    public static boolean validateAge(int age){
        return age>=18;
    }
    public static boolean validateGender(String gender){
        return gender.matches("^[a-zA-Z ]+$");
    }

    public static void main(String[] args) {
        String email = "atharavakop7@gmail.com";
        boolean validEmail = validateEmail(email);
        System.out.println("Email is valid: " + validEmail);
        String phone = "9848751181";
        boolean validPhone = validatePhone(phone);
        System.out.println("Phone is valid: " + validPhone);
    }
}
