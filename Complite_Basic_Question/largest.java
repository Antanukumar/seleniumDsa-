
public class largest {

    public static void main(String[] args) {

        int arr[] = {45, 85, 2, 456, 62, 6};

        int max = arr[0];

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] > max) {
                max = arr[i];
            }
        }

        System.out.println("Smallest element: " + max);
    }
}
