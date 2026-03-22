/*Display this GP - 1,2,4,8.. upto ‘n’
terms*/

import java.util.Scanner;
public class GP {
    static void main(String[] args) {
//        jab bhi n terms use a nd d
        int a = 1, r = 2;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the no. n :");
        int n = sc.nextInt();
        for(int i=1;i<=n;i++){
            a = a * r;
             System.out.print(a + " ");
        }

    }
}
