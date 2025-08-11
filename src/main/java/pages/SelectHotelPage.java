package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.aventstack.extentreports.Status;

public class SelectHotelPage extends BasePage {

	@FindBy(xpath = "//input[@id='hotel_name_0']")
	WebElement checkHotelName;
	
	public void checkHotelName(String text)
	{
		verifyTextPresentAsValue(checkHotelName,text);
		test.log(Status.INFO, "Hotel name is matched...");
	}
	@FindBy(xpath = "//input[@id='arr_date_0']")
	WebElement checkArrivalDate;
	
	public void checkArrivalDate(String text)
	{
		verifyTextPresentAsValue(checkArrivalDate,text);
		test.log(Status.INFO, "Arrival date is matched...");
	}
	@FindBy(xpath = "//input[@id='dep_date_0']")
	WebElement checkDepartureDate;
	
	public void checkDepartureDate(String text)
	{
		verifyTextPresentAsValue(checkDepartureDate,text);
		test.log(Status.INFO, "Departure date is matched...");
	}
	@FindBy(xpath = "//input[@id='rooms_0']")
	WebElement checkNumberOfRooms;
	
	public void checkNumberOfRooms(String text)
	{
		verifyTextPresentAsValue(checkNumberOfRooms,text);
		test.log(Status.INFO, "Number of room are matched...");
	}
	@FindBy(xpath = "//input[@id='room_type_0']")
	WebElement checkRoomType;
	
	public void checkRoomType(String text)
	{
		verifyTextPresentAsValue(checkRoomType,text);
		test.log(Status.INFO, "Room Type values are matched...");
	}
	@FindBy(xpath = "//input[@id='total_price_0']")
	WebElement checkTotalPrice;
	
	public void checkTotalPrice(String text)
	{
		verifyTextPresentAsValue(checkTotalPrice,text);
		test.log(Status.INFO, "Total Price values are matched...");
	}
	@FindBy(xpath = "//input[@id='radiobutton_0']")
	WebElement clickRadioButton;
	
	public void clickRadioButton()
	{
		click(clickRadioButton);
		test.log(Status.INFO, "Radio button clicked...");
	}
	@FindBy(xpath = "//input[@id='continue']")
	WebElement clickContinueButton;

	public void clickContinueButton() {
		click(clickContinueButton);
	}
}
