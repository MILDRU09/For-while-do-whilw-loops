/*Print numbers from ‘n’ to 1.*/

import java.util.Scanner;
public class quest4 {
    static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("enter value of n: ");
        int n= sc.nextInt();
        for(int i = n ; i>=1; i--){
            System.out.print(i+ " " );
        }
    }
}
