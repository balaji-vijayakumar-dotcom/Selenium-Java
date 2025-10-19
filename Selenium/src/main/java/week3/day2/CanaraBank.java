package week3.day2;

public abstract class CanaraBank implements Payments {

	public void recordPaymentsDetails() {

		System.out.println("Payment Detials Records are Printed");
	}

	public void cashOnDelivary() {

		System.out.println("Order taken by Cash On Delivary");

	}

	public void upiPayments() {

		System.out.println("Order taken by Upi Payment");

	}

	public void cardPayments() {

		System.out.println("Order taken by Card Payment");

	}

	public void internetBanking() {

		System.out.println("Order taken by Internet Banking Payment");

	}

//	public static void main(String[] args) {
//	}
}
