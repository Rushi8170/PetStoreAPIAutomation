package api.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import api.endpoints.StroreEndpoints;
import api.endpoints.UserEndPoints;
import api.endpoints.UserEndPoints2;
import api.payload.Store;
import api.payload.User;
import api.utilities.DataProviders;
import io.restassured.response.Response;

public class DataDrivernTest {
	
	@Test(priority = 1, dataProvider = "Data", dataProviderClass = DataProviders.class)
	public void ceateUser(String userID, String userName, String fName, String lName, String uEmail, String pwd, String ph) {
		User payload = new User();
		
		payload.setId(Integer.parseInt(userID));
		payload.setUsername(userName);
		payload.setFirstname(fName);
		payload.setLastname(lName);
		payload.setEmail(uEmail);
		payload.setPassword(pwd);
		payload.setPhone(ph);
		
		
		Response response = UserEndPoints2.createUser(payload);

		//response.then().log().all();
		Assert.assertEquals(response.getStatusCode(), 200);
	}
	
	@Test(priority = 2, dataProvider = "UserNames", dataProviderClass = DataProviders.class)
	public void deleteUser(String username) {
		Response response = UserEndPoints2.deleteUser(username);
		Assert.assertEquals(response.getStatusCode(), 200);
	}
	
}
