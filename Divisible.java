import java.util.Scanner;
public class Divisible {
    public static void main(String[] args) {
        
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the  n");
        int N=sc.nextInt();
        for (int i = 1;i<N; i++) {
            if(i%2==0&&i%5==0)
            {
                System.out.println(i);
            }
            
        }
    }
    
}
