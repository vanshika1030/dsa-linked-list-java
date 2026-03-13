import java.util.*;

public class merge_sort_in_place {
    public static int[] mergeSort(int[] arr, int start, int end) {

        if (start == end) {
            return new int[]{arr[start]};
        }

        int mid = start + (end - start) / 2;

        int[] left = mergeSort(arr, start, mid);
        int[] right = mergeSort(arr, mid + 1, end);

        return merge(left, right);
    }

    public static int[] merge(int[] left, int[] right) {

        int[] temp = new int[left.length + right.length];

        int i = 0, j = 0, k = 0;

        while (i < left.length && j < right.length) {
            if (left[i] <= right[j]) {
                temp[k++] = left[i++];
            } else {
                temp[k++] = right[j++];
            }
        }

        while (i < left.length) {
            temp[k++] = left[i++];
        }

        while (j < right.length) {
            temp[k++] = right[j++];
        }

        return temp;
    }

    public static void main(String[] args) {

        int[] arr = {5,3,8,2,1,4};

        int[] result = mergeSort(arr, 0, arr.length - 1);

        System.out.println(Arrays.toString(result));
    }
}