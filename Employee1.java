import java.util.ArrayList;
class Employee{
private int employeeId;
private String employeeName;
Employee(int employeeId,String employeeName){
this.employeeId=employeeId;
this.employeeName=employeeName;
}
public int getEmployeeId(){
return employeeId;
}
public String getEmployeeName(){
return employeeName;
}
}
class Project{
private String projectName;
private int duration;
private String status;
private ArrayList<Employee> employees;
Project(String projectName,int duration,String status){
this.projectName=projectName;
this.duration=duration;
this.status=status;
employees=new ArrayList<>();
}
public void addEmployee(Employee employee){
for(Employee e:employees){
if(e.getEmployeeId()==employee.getEmployeeId()){
System.out.println("Employee Already Allocated");
return;
}
}
employees.add(employee);
System.out.println("Employee Allocated Successfully");
}
public void displayProject(){
System.out.println("\n--- Project Details ---");
System.out.println("Project Name: "+projectName);
System.out.println("Duration: "+duration+" Months");
System.out.println("Status: "+status);
System.out.println("--- Team Members ---");
for(Employee e:employees){
System.out.println(e.getEmployeeId()+" "+e.getEmployeeName());
}
}
}
class Team extends Employee{
private String teamName;
Team(int id,String name,String teamName){
super(id,name);
this.teamName=teamName;
}
public String getTeamName(){
return teamName;
}
}
class ProjectManager extends Employee{
private String department;
ProjectManager(int id,String name,String department){
super(id,name);
this.department=department;
}
public String getDepartment(){
return department;
}
}
public class Employee1{
public static void main(String[] args){
Employee e1=new Employee(101,"Gowri");
Employee e2=new Employee(102,"Ramesh");
Employee e3=new Employee(103,"Suresh");
Team t1=new Team(104,"Kiran","Development Team");
ProjectManager pm=new ProjectManager(105,"Raj","IT");
Project p1=new Project("Hospital Management",6,"Ongoing");
p1.addEmployee(e1);
p1.addEmployee(e2);
p1.addEmployee(e3);
p1.addEmployee(e1);
p1.displayProject();
System.out.println("\nTeam Name: "+t1.getTeamName());
System.out.println("Project Manager: "+pm.getEmployeeName());
System.out.println("Department: "+pm.getDepartment());
}
}