package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.aventstack.extentreports.Status;

public class HotelBookingConformation extends BasePage {

	@FindBy(xpath = "//a[text()='Logout']")
	WebElement logOutButton;
	public void logOutButton() {
		click(logOutButton);
		test.log(Status.INFO, "Clicked on Logout button...");
	}
}
