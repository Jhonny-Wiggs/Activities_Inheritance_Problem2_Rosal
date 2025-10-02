package inheritanceProblem2;

public class Electronics extends Product{
	double fee;
	
	Electronics(String name, double price, double fee){
		super(name, price);
		this.fee = fee;
	}
	
	double getFinalSalary() {
		return price + fee;
	}
}
