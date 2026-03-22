/*Take input from user and Count digits of a number*/


import java.util.Scanner;
public class quest01 {
    static void main(String[] args) {
        Scanner sc = new  Scanner(System.in);
        int n= sc.nextInt();
        if(n==0) n=1;
        int count=0;
        while(n!=0){
            n=n/10;
            count++;
        }
        System.out.println(count);
    }
}
