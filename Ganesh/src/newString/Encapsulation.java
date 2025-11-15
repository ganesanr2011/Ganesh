package newString;

public class Encapsulation {
private int accNo;
private String name;
private double amount;

	public int getAccNo() {
	return accNo;
}

public void setAccNo(int accNo) {
	this.accNo = accNo;
}

public String getName() {
	return name;
}

public void setName(String name) {
	this.name = name;
}

public double getAmount() {
	return amount;
}

public void setAmount(double amount) {
	this.amount = amount;
}

	public static void main(String[] args) {
		
Encapsulation ec = new Encapsulation();
ec.setAccNo(364597);
System.out.println(ec.getAccNo());
	}

}
