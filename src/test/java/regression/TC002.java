package regression;

import java.util.HashMap;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import pages.SearchHotelPage;
import utils.UtilKit;

public class TC002 extends BaseTest {
	
	
	@Test(dataProvider = "getTestData")
	public void  toVerifyCheckOutDateAcceptsLaterThanCheckInDate(HashMap<String, String>  dataMap)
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


	}
	
	@DataProvider
	public Object[][] getTestData()
	{
		
		Object[][] data=new Object[1][1];
		
		data[0][0]=UtilKit.getTestDataFromExcel("TC-002");
		
		return data;
		
	}

}
