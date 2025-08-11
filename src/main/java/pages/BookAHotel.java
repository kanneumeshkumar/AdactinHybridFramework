package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.aventstack.extentreports.Status;

public class BookAHotel extends BasePage{

	@FindBy(xpath = "//input[@id='first_name']")
	WebElement firstNameTextBox;
	
	public void firstNameTextBox(String text) {
		type(firstNameTextBox,text );
		test.log(Status.INFO, "Entered the first name...");
	}
	@FindBy(xpath = "//input[@id='last_name']")
	WebElement lastNameTextBox;
	
	public void lastNameTextBox(String text) {
		type(lastNameTextBox,text );
		test.log(Status.INFO, "Entered the last name...");
	}
	@FindBy(xpath = "//textarea[@id='address']")
	WebElement billingAddressTextBox;
	
	public void billingAddressTextBox(String text) {
		type(billingAddressTextBox,text );
		test.log(Status.INFO, "Entered the billing address...");
	}
	@FindBy(xpath = "//input[@id='cc_num']")
	WebElement creditCardNumberTextBox;
	
	public void creditCardNumberTextBox(String text) {
		type(creditCardNumberTextBox,text );
		test.log(Status.INFO, "Entered the credit card number...");
	}
	@FindBy(xpath = "//select[@id='cc_type']")
	WebElement selectCreditCardTypeFromDropDown;
	
	public void selectCreditCardTypeFromDropDown(String text) {
		selectOptionFromDropdown(selectCreditCardTypeFromDropDown, text);
		test.log(Status.INFO, "Selected the Credit Card Type...");
	}
	@FindBy(xpath = "//select[@id='cc_exp_month']")
	WebElement selectMonthFromDropDown;
	
	public void selectMonthFromDropDown(String text) {
		selectOptionFromDropdown(selectMonthFromDropDown, text);
		test.log(Status.INFO, "Selected the month...");
	}
	@FindBy(xpath = "//select[@id='cc_exp_year']")
	WebElement selectYearFromDropDown;
	
	public void selectYearFromDropDown(String text) {
		selectOptionFromDropdown(selectYearFromDropDown, text);
		test.log(Status.INFO, "Selected the year...");
	}
	@FindBy(xpath = "//input[@id='cc_cvv']")
	WebElement cvvTextBox;
	
	public void cvvTextBox(String text) {
		type(cvvTextBox, text);
		test.log(Status.INFO, "Entered the CVV...");
	}
	@FindBy(xpath = "//input[@id='book_now']")
	WebElement bookNowButton;
	
	public void bookNowButton() {
		click(bookNowButton);
		test.log(Status.INFO, "Clicked on Book Now button...");
	}
	
}
