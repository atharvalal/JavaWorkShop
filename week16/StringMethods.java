package week16;

import java.util.Scanner;

public class StringMethods {
    public static char getCharAtIndex(String str, int index) {
        if (str == null) {
            throw new IllegalArgumentException("str cannot be null");
        }
        if (index < 0 || index >= str.length()) {
            throw new IndexOutOfBoundsException("index: " + index + ", length: " + str.length());
        }
        return str.charAt(index-1);
    }
    public static String getIndexOfChar(String str, char specificChar){
        return String.valueOf(str.indexOf(specificChar)+1);
    }
    public static boolean doesContains(String str,String givenWord){
        return str.contains(givenWord);
    }
    public static String toUpperCase(String str){
        return str.toUpperCase();
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        int index = sc.nextInt();
        sc.nextLine();
        char specificChar = sc.nextLine().charAt(0);
        char ch = getCharAtIndex(str, index);
        System.out.println("Character at index " + index + ": " + ch);
        System.out.println(getIndexOfChar(str,specificChar));
        String givenWord = sc.nextLine();
        System.out.println(doesContains(str,givenWord));


    }
}
