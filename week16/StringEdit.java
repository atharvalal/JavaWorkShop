package week16;

public class StringEdit {
    public static void main(String[] args) {
        String word =" London MetroPolitan University ";
        System.out.println(word.trim());
        System.out.println(word.substring(0,10));
        String[] words = word.strip().split("\\s+");
        for (String w : words) {
            System.out.println(w);
        }


    }
}
