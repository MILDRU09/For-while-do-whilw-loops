/*WAP yo print of number is composite or not*/
//2 or more factors

import java.util.Scanner;

public class Break_continue {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of n ");
        int n = sc.nextInt();

        for (int i =2; i<=n-1;i++){
            if(n%i ==0){ //i ka ek factor nikla hai khali
                System.out.println(" No. is composite! ");
                break;
            }
        }
//1hrs58

    }
}
