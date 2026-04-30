package week28;
public class PeakElement {

    public static int findPeak(int[] arr, int left, int right) {
        if (left == right) return left;

        int mid = (left + right) / 2;

        if (arr[mid] > arr[mid + 1]) {
            return findPeak(arr, left, mid);
        } else {
            return findPeak(arr, mid + 1, right);
        }
    }

    public static void main(String[] args) {
        int[] arr = {10, 20, 15, 5, 23, 90, 67};

        int peakIndex = findPeak(arr, 0, arr.length - 1);
        System.out.println("Peak element is " + arr[peakIndex] + " at index " + peakIndex);
    }
}