public class Q24 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int left = 0, right = arr.length - 1;
        while (left < right) {
            int temp = arr[left];
            arr[left]  = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
        System.out.print("Reversed array: ");
        for (int x : arr) System.out.print(x + " ");
        System.out.println();
    }
}
