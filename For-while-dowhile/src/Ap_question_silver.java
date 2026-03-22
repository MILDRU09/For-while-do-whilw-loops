/*Display this AP =  2,5,8,11.. upto ‘n’
terms*/

import java.util.Scanner;
public class Ap_question_silver {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of n");
        int n = sc.nextInt();
        for(int i=2; i<=3*n-1 ; i+=3){
            System.out.print(i+" ");
        }
    }
}


//An = a+(n-1)d
//Sn = n/2 [ 2 a + (n-1)d ]