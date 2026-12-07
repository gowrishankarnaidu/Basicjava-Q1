import java.util.ArrayList;
class MenuItem{
private int id;
private String name;
private double price;
MenuItem(int id,String name,double price){
this.id=id;
this.name=name;
this.price=price;
}
public int getId(){
return id;
}
public String getName(){
return name;
}
public double getPrice(){
return price;
}
}
class Customer{
private int id;
private String name;
Customer(int id,String name){
this.id=id;
this.name=name;
}
public int getId(){
return id;
}
public String getName(){
return name;
}
}
class Order{
private Customer customer;
private ArrayList<MenuItem> items;
Order(Customer customer){
this.customer=customer;
items=new ArrayList<>();
}
public void addItem(MenuItem item){
items.add(item);
}
public double calculateTotal(){
double total=0;
for(MenuItem item:items){
total=total+item.getPrice();
}
if(total>=1000){
total=total-(total*10/100);
}
return total;
}
public void displayOrder(){
System.out.println("\n--- Order Details ---");
System.out.println("Customer ID: "+customer.getId());
System.out.println("Customer Name: "+customer.getName());
for(MenuItem item:items){
System.out.println(item.getName()+" - "+item.getPrice());
}
System.out.println("Total Bill: "+calculateTotal());
}
}
class Restaurant{
private ArrayList<MenuItem> menu;
Restaurant(){
menu=new ArrayList<>();
}
public void addMenuItem(MenuItem item){
menu.add(item);
}
public void displayMenu(){
System.out.println("--- Restaurant Menu ---");
for(MenuItem item:menu){
System.out.println(item.getId()+" "+item.getName()+" - "+item.getPrice());
}
}
}
public class Restaurant1{
public static void main(String[] args){
Restaurant restaurant=new Restaurant();
MenuItem m1=new MenuItem(1,"Pizza",500);
MenuItem m2=new MenuItem(2,"Burger",300);
MenuItem m3=new MenuItem(3,"Biryani",400);
restaurant.addMenuItem(m1);
restaurant.addMenuItem(m2);
restaurant.addMenuItem(m3);
restaurant.displayMenu();
Customer c1=new Customer(101,"Gowri");
Order o1=new Order(c1);
o1.addItem(m1);
o1.addItem(m2);
o1.addItem(m3);
o1.displayOrder();
}
}