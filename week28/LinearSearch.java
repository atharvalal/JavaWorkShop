package week28;

public class LinearSearch {

    public static int linearSearch(int[] arr , int index, int key ){
        if(index == arr.length) return -1;
        if(arr[index] == key) return index;
        return linearSearch(arr, index + 1, key);
    }

    public static void main(String[] args) {
        int[] arr = {10,30,50,70,90};
        int key = 50;
        int index = 0;
        int result = linearSearch(arr, index, key);
        if (result == -1){
            System.out.println("Key not found");
        }else {
            System.out.println("Key is found at index "+result);
        }
    }
}
