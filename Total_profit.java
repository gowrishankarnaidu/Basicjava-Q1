import java.util.Scanner;
public class Total_profit {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        double profit_p=sc.nextDouble();
        double cost=sc.nextDouble();
        double a=cost/100;
        double b=profit_p*a;
        double ts_p=b+a;

System.out.println(ts_p);
        
    }
    
}
