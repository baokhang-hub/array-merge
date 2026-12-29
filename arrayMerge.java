import java.util.Scanner;

/**
 * arrayMerge
 */
public class arrayMerge {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập kích thước mảng 1: ");
        int[] array1 = new int[scanner.nextInt()];
        System.out.println("Nhập các phần tử của mảng 1:");
        for (int i = 0; i < array1.length; i++) {
            array1[i] = scanner.nextInt();
        }

        System.out.print("Nhập kích thước mảng 2: ");
        int[] array2 = new int[scanner.nextInt()];
        System.out.println("Nhập các phần tử của mảng 2:");
        for (int i = 0; i < array2.length; i++) {
            array2[i] = scanner.nextInt();
        }

        int[] array3 = new int[array1.length + array2.length];

        for (int i = 0; i < array1.length; i++) {
            array3[i] = array1[i];
        }

        for (int i = 0; i < array2.length; i++) {
            array3[array1.length + i] = array2[i];
        }

        System.out.println("Mảng sau khi gộp:");
        for (int value : array3) {
            System.out.print(value + " ");
        }

        scanner.close();
    }
}
