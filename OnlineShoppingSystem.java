package inheritanceProblem2;

import javax.swing.JOptionPane;

public class OnlineShoppingSystem {

	public static void main(String[] args) {
		
		String name = JOptionPane.showInputDialog("Enter product name: ");
		double price = Double.parseDouble(JOptionPane.showInputDialog("Enter price: "));
		
		double total;
		int choice = JOptionPane.showOptionDialog(null, "Enter product type (electronics/clothes):", 
														"ANSWER DA QUESTION ( -_•)▄︻デ══━一", 
														JOptionPane.YES_NO_OPTION, 
														JOptionPane.QUESTION_MESSAGE, 
														null, new String[] { 
															"Electronics", "Clothes"
														}, "Employee");
		
		if (choice == 0) {
			double fee = Double.parseDouble(JOptionPane.showInputDialog("Enter warranty fee: "));
			total = new Electronics(name, price, fee).getFinalSalary();
		}else {
			double discount = Double.parseDouble(JOptionPane.showInputDialog("Enter discount: "));
			total = new Clothes(name, price, discount).getFinalSalary();
		}
		
		JOptionPane.showMessageDialog(null, String.format("Final price of electronic: %.2f", total));
	}

}
