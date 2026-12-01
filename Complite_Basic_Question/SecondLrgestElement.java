
public class SecondLrgestElement {

    public static void main(String[] args) {

        int a[] = {41, 5, 55, 85, 52, 1};

        int max1 = a[0];
        int max2 = a[1];

        if (max1 < max2) {
            int temp = max1;
            max1 = max2;
            max2 = temp;
        }

        for (int i = 2; i < a.length; i++) {

            if (a[i] > max1) {

                max2 = max1;
                max1 = a[i];

            } else if (a[i] > max2) {

                max2 = a[i];
            }
        }

        System.out.println("Largest element: " + max1);
        System.out.println("Second largest element: " + max2);
    }
}
