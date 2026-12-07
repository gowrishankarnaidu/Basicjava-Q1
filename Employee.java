import java.util.Scanner;
class Employee{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int working_h=sc.nextInt();
        int regular=200;
        int regular_h=40;
        int a = 0;
        if(working_h>40){
            a =working_h-regular_h;
        }
        int over_pay=(a*300);
        int regular_pay=regular_h*200;
        if(working_h>40){
            System.out.println(over_pay+regular_pay);
        }
        else{
            System.out.println(regular_pay);
        }
    }
}