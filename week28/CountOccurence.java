package week28;

public class CountOccurence {
    public static int countOccurence(int[] arr , int index, int key){
        if(index >= arr.length) return 0;
        if (arr[index]==key){
            return 1 + countOccurence(arr, index + 1, key);
        }
        return countOccurence(arr, index + 1, key);
    }

    public static void main(String[] args) {
        int[] arr = {50,30,50,70,90};
        int key = 50;
        int index = 0;
        int result = countOccurence(arr, index, key);
        System.out.println("Key is found " + result + " times");
    }
}
