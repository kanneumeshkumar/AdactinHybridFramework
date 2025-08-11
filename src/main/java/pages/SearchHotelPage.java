package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchHotelPage extends BasePage {
	
	public SearchHotelPage()
	{
		//PageFactory.initElements(driver, this);
		super();
	}
	
	@FindBy(xpath = "//input[@id='username_show']")
	WebElement helloUsernameText;
	
	public void helloUsernameText(String username)
	{
		//helloUsernameText.getText().contains(username);
		verifyTextPresentAsValue(helloUsernameText,username); 
	}
	@FindBy(xpath = "//select[@id='location']")
	WebElement selectLocationFromDropDown;
	
	public void selectLocationFromDropDown(String option)
	{
		selectOptionFromDropdown(selectLocationFromDropDown,option);
	}
	@FindBy(xpath = "//select[@id='hotels']")
	WebElement selectHotelFromDropDown;
	
	public void selectHotelFromDropDown(String option)
	{
		selectOptionFromDropdown(selectHotelFromDropDown,option);
	}
	@FindBy(xpath = "//select[@id='room_type']")
	WebElement selectRoomTypeFromDropDown;
	
	public void selectRoomTypeFromDropDown(String option)
	{
		selectOptionFromDropdown(selectRoomTypeFromDropDown,option);
	}
	@FindBy(xpath = "//select[@id='room_nos']")
	WebElement selectNumberOfRoomsFromDropDown;
	
	public void selectNumberOfRoomsFromDropDown(String option)
	{
		selectOptionFromDropdown(selectNumberOfRoomsFromDropDown,option);
	}
	@FindBy(xpath = "//input[@id='datepick_in']")
	WebElement clearCheckInTextbox;
	
	public void clearCheckInTextbox()
	{
		clearTextbox(clearCheckInTextbox);
	}
	@FindBy(xpath = "//input[@id='datepick_in']")
	WebElement checkInDateTextBox;
	
	public void checkInDateTextBox(String text)
	{
		type(checkInDateTextBox, text);
	}
	@FindBy(xpath = "//input[@id='datepick_out']")
	WebElement clearCheckOutTextbox;
	
	public void clearCheckOutTextbox()
	{
		clearTextbox(clearCheckOutTextbox);
	}
	@FindBy(xpath = "//input[@id='datepick_out']")
	WebElement checkOutDateTextBox;
	
	public void checkOutDateTextBox(String text)
	{
		type(checkOutDateTextBox, text);
	}
	@FindBy(xpath = "//select[@id='adult_room']")
	WebElement selectAdultsPerRoomFromDropDown;
	
	public void selectAdultsPerRoomFromDropDown(String option)
	{
		selectOptionFromDropdown(selectAdultsPerRoomFromDropDown, option);
	}
	@FindBy(xpath = "//select[@id='child_room']")
	WebElement selectChildrenPerRoomFromDropDown;
	
	public void selectChildrenPerRoomFromDropDown(String option)
	{
		selectOptionFromDropdown(selectChildrenPerRoomFromDropDown, option);
	}
	@FindBy(xpath = "//input[@id='Submit']")
	WebElement searchButton;
	
	public void searchButton() {
		click(searchButton);
	}
	

}
