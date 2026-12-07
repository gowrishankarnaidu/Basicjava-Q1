class Patient{
private int id,age;
private String name,disease;
private double fee;

public void setId(int id){
this.id=id;
}
public void setName(String name){
this.name=name;
}
public void setAge(int age){
if(age>0){
this.age=age;
}
else{
System.out.println("Invalid age");
}
}
public void setDisease(String disease){
this.disease=disease;
}
public void setFee(double fee){
if(fee>0){
this.fee=fee;
}
else{
System.out.println("Invalid fee");
}
}
public int getId(){
return id;
}
public String getName(){
return name;
}
public int getAge(){
return age;
}
public String getDisease(){
return disease;
}
public double getFee(){
return fee;
}
void display(){
System.out.println("Patient ID: "+id);
System.out.println("Name: "+name);
System.out.println("Age: "+age);
System.out.println("Disease: "+disease);
System.out.println("Consultation Fee: "+fee);
}
}
class Main{
public static void main(String[] args){
Patient p1=new Patient();
p1.setId(101);
p1.setName("Gowri");
p1.setAge(19);
p1.setDisease("Fever");
p1.setFee(500);
p1.display();

Patient p2=new Patient();
p2.setId(102);
p2.setName("Ravi");
p2.setAge(25);
p2.setDisease("Cold");
p2.setFee(300);
p2.display();
}
}