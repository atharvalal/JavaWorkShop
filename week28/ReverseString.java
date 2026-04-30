package week28;
public class ReverseString {

    public static String reverseString(String str, int index) {
        if (index < 0) return "";
        return str.charAt(index) + reverseString(str, index - 1);
    }

    public static void main(String[] args) {
        String str = "hello";
        String result = reverseString(str, str.length() - 1);
        System.out.println("Reversed: " + result);
    }
}