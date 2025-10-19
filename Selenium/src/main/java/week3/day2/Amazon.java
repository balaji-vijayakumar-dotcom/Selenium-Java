package week3.day2;

public class Amazon extends CanaraBank {
	
	public void orderdetial() {
		
		System.out.println("Select the Product and Add to Cart for Payment Process");
	}
	
	public static void main(String[] args) {
		
		Amazon awz = new Amazon();
		
		awz.cardPayments();
		awz.cashOnDelivary();
		awz.recordPaymentsDetails();
		awz.orderdetial();
	}
	
	

}
