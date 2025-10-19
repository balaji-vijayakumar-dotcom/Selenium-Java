package week3.Assignment;

public class Elements {

	public static void main(String[] args) {

		Button submitButton = new Button();
		submitButton.click();
		submitButton.setText("Submit");
		submitButton.submit();

		TextField textField = new TextField();
		textField.click();
		textField.setText("Hello");
		System.out.println("Text retrieved: " + textField.getText());

		CheckBoxButton checkBoxButton = new CheckBoxButton();
		checkBoxButton.click();
		checkBoxButton.submit();
		checkBoxButton.clickCheckBoxButton();

		RadioButton radioButton = new RadioButton();
		radioButton.click();
		radioButton.submit();
		radioButton.selectRadioButton();

	}

}
