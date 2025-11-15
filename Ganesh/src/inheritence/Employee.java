package inheritence;
class Employee1{// super/sub class
private String name;
private double Salary;
Employee1(String na, double sa)
{
	name=na;
	Salary=sa;
	}
//Employee1(){name=""; Salary=0.0;}

public String getname() {return name;}
public void setname(String n) {name=n;}
public double getsalary() {return Salary;}
public void setsalary(double s) {Salary=s;}
public void raisesalary(double s) {Salary+= Salary*s/100;}
}
class Manager extends Employee1{ // derived/ sub class
	double bonus;
	Manager(String na, double sa, double k)
	{
		super(na,sa);
		bonus=k;
	}
	public double getsalary()// method overriding
	{
		return super.getsalary()+bonus;
	}
public class Employee{	
public static void main(String[] args) {
Employee1 emp= new Employee1("Raj",48500);
emp.raisesalary(12);
System.out.println(emp.getsalary());
Manager man= new Manager("Murugeshsri",40000,10000);
System.out.println(man.getsalary());
Employee1 emp1= new Manager("Ganesan",12000,5000);// polymorphism
int[] arr = new int[50];
Employee1[] employee=new Employee1[4];
employee[0]=new Employee1("Raj",14000);
employee[1]=new Employee1("victor",15000);
employee[2]=new Employee1("Kevin",14000);
employee[3]=emp1;
for(Employee1 e:employee)//dynamic binding refers to execute the correct  
{//override method based on the object referred from base or derived class
// An object is used to refer both base and derived methods is called
	//polymorphisom and same object is used to refer the correct override
	// method is called dynamic binding
	System.out.println(e.getname()+"  "+ e.getsalary());
}
	}

}}
