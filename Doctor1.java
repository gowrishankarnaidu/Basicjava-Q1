class Person{
private int id;
private String name;
private int age;
Person(int id,String name,int age){
this.id=id;
this.name=name;
this.age=age;
}
public int getId(){return id;}
public String getName(){return name;}
public int getAge(){return age;}
}
class Doctor extends Person{
private String specialization;
Doctor(int id,String name,int age,String specialization){
super(id,name,age);
this.specialization=specialization;
}
public String getSpecialization(){return specialization;}
}
class Patient extends Person{
private String disease;
Patient(int id,String name,int age,String disease){
super(id,name,age);
this.disease=disease;
}
public String getDisease(){return disease;}
}
class Appointment{
private Doctor doctor;
private Patient patient;
private String date;
private double consultationFee;
private boolean available=true;
Appointment(Doctor doctor,Patient patient,String date,double consultationFee){
this.doctor=doctor;
this.patient=patient;
this.date=date;
this.consultationFee=consultationFee;
}
public void bookAppointment(){
if(available){
available=false;
System.out.println("Appointment Booked Successfully");
}else{
System.out.println("Appointment Slot is Not Available");
}
}
public void displayDetails(){
System.out.println("\n--- Appointment Details ---");
System.out.println("Doctor ID: "+doctor.getId());
System.out.println("Doctor Name: "+doctor.getName());
System.out.println("Specialization: "+doctor.getSpecialization());
System.out.println("Patient ID: "+patient.getId());
System.out.println("Patient Name: "+patient.getName());
System.out.println("Disease: "+patient.getDisease());
System.out.println("Appointment Date: "+date);
System.out.println("Consultation Fee: "+consultationFee);
System.out.println("Available: "+available);
}
}
public class Doctor1{
public static void main(String[] args){
Doctor d1=new Doctor(101,"Ramesh",40,"Cardiologist");
Patient p1=new Patient(201,"Gowri",19,"Fever");
Appointment a1=new Appointment(d1,p1,"10-12-2026",500);
a1.bookAppointment();
a1.displayDetails();
a1.bookAppointment();
}
}