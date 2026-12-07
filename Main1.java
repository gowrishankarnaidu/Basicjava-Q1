class DigitalWallet{
int user_id;
String username;
private double balance;

DigitalWallet(int user_id,String username,double balance){
this.user_id=user_id;
this.username=username;
this.balance=balance;
}
void addMoney(double amount){
if(amount>0){
balance=balance+amount;
System.out.println("Money added successfully");
System.out.println("Balance: "+balance);
}
else{
System.out.println("Invalid amount");
}
}
void makePayment(double amount){
if(amount>0&&amount<=balance){
balance=balance-amount;
System.out.println("Payment successful");
System.out.println("Balance: "+balance);
}
else{
System.out.println("Insufficient balance or invalid amount");
}
}
void display(){
System.out.println("User ID: "+user_id);
System.out.println("Username: "+username);
System.out.println("Wallet Balance: "+balance);
}
}
class Main1{
public static void main(String[] args){
DigitalWallet d1=new DigitalWallet(101,"Gowri",5000);
DigitalWallet d2=new DigitalWallet(102,"Ravi",3000);
d1.display();
d1.addMoney(1000);
d1.makePayment(2000);
d1.display();
d2.display();
d2.makePayment(4000);
}
}