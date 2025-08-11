package regression;

import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.BookAHotel;
import pages.HotelBookingConformation;
import pages.LoginPage;
import pages.SearchHotelPage;
import pages.SelectHotelPage;
import utils.UtilKit;

public class TC009 extends BaseTest {
	
	
	@Test(dataProvider = "getTestData")
	public void toVerifyAllDetailsInHotelReservationPageAndClickingOnLogout(HashMap<String, String>  dataMap)
	{
		//Page Initialize  -- Login Page 
		
		//LoginPage loginPage=PageFactory.initElements(driver, LoginPage.class);
		
		LoginPage loginPage=new LoginPage();
		
		loginPage.usernameTextbox(dataMap.get("username"));
		
		loginPage.passwordTextbox(dataMap.get("password"));
		
		loginPage.loginButton();
		
		//SearchHotelPage searchHotelPage=PageFactory.initElements(driver, SearchHotelPage.class);
		
		SearchHotelPage searchHotelPage=new SearchHotelPage();
		
		searchHotelPage.verifyTitle(dataMap.get("expTitle"));
		SearchHotelPage searchHotel = new SearchHotelPage();
		searchHotel.selectLocationFromDropDown(dataMap.get("Location"));
		searchHotel.selectHotelFromDropDown(dataMap.get("Hotel"));
		searchHotel.selectRoomTypeFromDropDown(dataMap.get("Roomtype"));
		searchHotel.selectNumberOfRoomsFromDropDown(dataMap.get("numberOfRooms"));
		searchHotel.clearCheckInTextbox();
		searchHotel.checkInDateTextBox(dataMap.get("checkInDate"));
		searchHotel.clearCheckOutTextbox();
		searchHotel.checkOutDateTextBox(dataMap.get("checkOutDate"));
		searchHotel.selectAdultsPerRoomFromDropDown(dataMap.get("adultsPerRoom"));
		searchHotel.selectChildrenPerRoomFromDropDown(dataMap.get("childrenPerRoom"));
		searchHotel.searchButton();
		
		SelectHotelPage selectHotelPage = new SelectHotelPage();
		selectHotelPage.verifyTitle(dataMap.get("expNextTitle"));
		selectHotelPage.checkHotelName(dataMap.get("hotelName"));
		selectHotelPage.checkArrivalDate(dataMap.get("CheckInDate"));
		selectHotelPage.checkDepartureDate(dataMap.get("CheckOutDate"));
		selectHotelPage.checkNumberOfRooms(dataMap.get("NumberOfRooms"));
		selectHotelPage.checkRoomType(dataMap.get("RoomType"));
		selectHotelPage.checkTotalPrice(dataMap.get("TotalPrice(excl.GST)"));
		selectHotelPage.clickRadioButton();
		selectHotelPage.clickContinueButton();
		selectHotelPage.verifyTitle(dataMap.get("ExpNextTitle"));
		
		 BookAHotel bookAHotel = new BookAHotel();
		 bookAHotel.firstNameTextBox(dataMap.get("FirstName"));
		 bookAHotel.lastNameTextBox(dataMap.get("LastName"));
		 bookAHotel.billingAddressTextBox(dataMap.get("BillingAddress"));
		 bookAHotel.creditCardNumberTextBox(dataMap.get("CreditCardNumber"));
		 bookAHotel.selectCreditCardTypeFromDropDown(dataMap.get("CreditCardType"));
		 bookAHotel.selectMonthFromDropDown(dataMap.get("ExpMonth"));
		 bookAHotel.selectYearFromDropDown(dataMap.get("ExpYear"));
		 bookAHotel.cvvTextBox(dataMap.get("CVV"));
		 bookAHotel.bookNowButton();
		 
		 HotelBookingConformation  hotelBookingConformation = new HotelBookingConformation();
		 hotelBookingConformation.verifyTitle(dataMap.get("ExpNext2Title"));
		 hotelBookingConformation.logOutButton();
		
		
	}
	
	@DataProvider
	public Object[][] getTestData()
	{
		
		Object[][] data=new Object[1][1];
		
		data[0][0]=UtilKit.getTestDataFromExcel("TC-009");
		
		return data;
		
	}

}
