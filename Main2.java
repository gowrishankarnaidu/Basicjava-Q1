class Employee{
int id;
String name,department;
Employee(int id,String name,String department){
this.id=id;
this.name=name;
this.department=department;
}
void display(){
System.out.println("Employee ID: "+id);
System.out.println("Name: "+name);
System.out.println("Department: "+department);
}
}
class TeachingStaff extends Employee{
String subject;
int teaching_hours;
TeachingStaff(int id,String name,String department,String subject,int teaching_hours){
super(id,name,department);
this.subject=subject;
this.teaching_hours=teaching_hours;
}
void display(){
super.display();
System.out.println("Subject: "+subject);
System.out.println("Teaching Hours: "+teaching_hours);
System.out.println("Salary: "+(teaching_hours*500));
System.out.println("----------------");
}
}
class NonTeachingStaff extends Employee{
String job_role;
int working_hours;
NonTeachingStaff(int id,String name,String department,String job_role,int working_hours){
super(id,name,department);
this.job_role=job_role;
this.working_hours=working_hours;
}
void display(){
super.display();
System.out.println("Job Role: "+job_role);
System.out.println("Working Hours: "+working_hours);
System.out.println("Salary: "+(working_hours*300));
System.out.println("----------------");
}
}
class Main2{
public static void main(String[] args){
TeachingStaff t1=new TeachingStaff(101,"Gowri","CSE","Java",40);
NonTeachingStaff n1=new NonTeachingStaff(102,"Ravi","Admin","Clerk",40);
t1.display();
n1.display();
}
}