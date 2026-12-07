abstract class Insurance{
private int insuranceId;
private String customerName;

Insurance(int insuranceId,String customerName){
this.insuranceId=insuranceId;
this.customerName=customerName;
}

public int getInsuranceId(){
return insuranceId;
}

public String getCustomerName(){
return customerName;
}

abstract double calculatePremium();

public void displayDetails(){
System.out.println("Insurance ID: "+insuranceId);
System.out.println("Customer Name: "+customerName);
System.out.println("Premium: "+calculatePremium());
}
}

class CarInsurance extends Insurance{
private double carValue;

CarInsurance(int id,String name,double carValue){
super(id,name);
this.carValue=carValue;
}

@Override
double calculatePremium(){
return carValue*0.05;
}
}

class BikeInsurance extends Insurance{
private double bikeValue;

BikeInsurance(int id,String name,double bikeValue){
super(id,name);
this.bikeValue=bikeValue;
}

@Override
double calculatePremium(){
return bikeValue*0.03;
}
}

class HealthInsurance extends Insurance{
private int age;

HealthInsurance(int id,String name,int age){
super(id,name);
this.age=age;
}

@Override
double calculatePremium(){
return age*500;
}
}

public class InsuranceManagement{
public static void main(String[] args){

Insurance i1=new CarInsurance(101,"Gowri",500000);
Insurance i2=new BikeInsurance(102,"Ramesh",100000);
Insurance i3=new HealthInsurance(103,"Suresh",25);

System.out.println("--- Car Insurance ---");
i1.displayDetails();

System.out.println("\n--- Bike Insurance ---");
i2.displayDetails();

System.out.println("\n--- Health Insurance ---");
i3.displayDetails();

}
}