
/*Print all even numbers from 1 to
100*/

public class question1 {
    static void main(String[] args) {
        for(int i=0 ; i<101; i++){
            if (i%2==0){
                System.out.print(i + "- "+"even, ");

            }
            else{
                System.out.print(i + "- "+"odd, ");
            }
        }
    }
}
