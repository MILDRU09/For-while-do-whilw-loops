/*Reverse of a number*/
/*Sum of number and reverse of number too*/

import java.util.Scanner;
public class Reverse_no {
    static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int n = sc.nextInt();
        int orig=n;
        int r=0;
        while(n!=0){
            r=r*10;
            r = r + (n%10);
            n=n/10;
        }
        System.out.println(r);
        int sum=orig+r;

        System.out.println(sum);
    }



}
