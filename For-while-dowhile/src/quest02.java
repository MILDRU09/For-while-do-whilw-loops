/*Print sum of digits of a number*/
//Rethink

import java.util.Scanner;
public class quest02 {
    static void main(String[] args) {
        Scanner sc = new  Scanner(System.in);
        int n= sc.nextInt();

        int sum=0;
        while(n!=0){
            sum=sum+ n%10;
            n=n/10;
        }
        System.out.println(sum>0 ? sum: -sum);
    }
}

