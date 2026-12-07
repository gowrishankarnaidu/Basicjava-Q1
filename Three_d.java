
import java.util.Scanner;

class Three_d{

public static void main(String[] args)
{
Scanner sc=new Scanner(System.in);
int num=sc.nextInt();
 String[] ones = {
        "Zero", "One", "Two", "Three", "Four",
        "Five", "Six", "Seven", "Eight", "Nine"
    };

    String[] tens = {
        "", "", "Twenty", "Thirty", "Forty",
        "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"
    };

    String[] teens = {
        "Ten", "Eleven", "Twelve", "Thirteen", "Fourteen",
        "Fifteen", "Sixteen", "Seventeen", "Eighteen", "Nineteen"
    };
    int h = num/100;
    int t = (num /10)%10;
    int o = (num%10);
    System.out.print(ones[h]+"hunred");


if (t == 1) {
        System.out.print(teens[o]);
    } else {
        if (t > 0) {
            System.out.print(tens[t] + " ");
        }

        if (o > 0) {
            System.out.print(ones[o]);
        }
    }
}


}