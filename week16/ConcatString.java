package week16;

import java.util.Scanner;

public class ConcatString {
    public String concatString(String str1, String str2){
        return str1.concat(str2);
    }

    public static void main(String[] args) {
        ConcatString cs = new ConcatString();
        Scanner sc = new Scanner(System.in);
        String str1 = sc.nextLine();
        String str2 = sc.nextLine();
        String finalString = cs.concatString(str1,str2);
        StringBuilder sb= new StringBuilder();
        sb.append(str1);
        sb.append(str2);
        String finalString2 = sb.toString();
        System.out.println(finalString);
        System.out.println(finalString2);
        System.out.println(finalString==finalString2);
        System.out.println(finalString.equals(finalString2));



    }
}
