/*Print this series = 99,95,91,87,.. upto
all terms which are positive*/


import java.util.Scanner;

public class apseries2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of n : ");
        int n = sc.nextInt();

       /* // AP series: 99, 95, 91...
        int a = 99, d = 4;
        for (int i = 1; i <= n; i++) {
            System.out.print(a + " ");
            a = a - d;
        }*/

//        System.out.println();

        // Second loop (only runs if condition is positive)
        for (int i = 1; i <= 103 - 4 * n; i++) {
            System.out.print(i + " ");
        }
    }
}
//An= 103-4n;

