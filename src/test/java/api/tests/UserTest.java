package api.tests;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.UserEndPoints;
import api.endpoints.UserEndPoints2;
import api.payload.User;
import io.restassured.response.Response;

public class UserTest {

	Faker faker;
	User payload;
	
	public Logger logger;

	@BeforeClass
	public void setUp() {
		faker = new Faker();
		payload = new User();

		payload.setId(faker.idNumber().hashCode());
		payload.setUsername(faker.name().username());
		payload.setFirstname(faker.name().firstName());
		payload.setLastname(faker.name().lastName());
		payload.setEmail(faker.internet().safeEmailAddress());
		payload.setPassword(faker.internet().password(5, 10));
		payload.setPhone(faker.phoneNumber().cellPhone());
		
		logger = LogManager.getLogger(this.getClass());
	}

	@Test(priority = 1)
	public void testPostUser() {
		logger.info("*****Creating user*****");
		Response response = UserEndPoints2.createUser(payload);

		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(), 200);
		logger.info("*****User is Created*****");
		
	}

	@Test(priority = 2)
	public void testGetUserByName() {
		logger.info("*****Reading user info*****");
		Response response = UserEndPoints2.readUser(this.payload.getUsername());
		response.then().log().all();

		Assert.assertEquals(response.getStatusCode(), 200);
		logger.info("*****User info is displayed*****");
	}

	@Test(priority = 3)
	public void testUpdateUserByName() {
		logger.info("*****Updating User*****");
		payload.setFirstname(faker.name().firstName());
		payload.setLastname(faker.name().lastName());
		payload.setEmail(faker.internet().safeEmailAddress());

		Response response = UserEndPoints2.updateUser(this.payload.getUsername(), payload);

		response.then().log().body();
		Assert.assertEquals(response.getStatusCode(), 200);
		
		Response responseAfterUpdate = UserEndPoints2.readUser(this.payload.getUsername());
		responseAfterUpdate.then().log().all();
		logger.info("*****User is updated*****");
	}
	
	@Test(priority = 4)
	public void testDeleteUser() {
		logger.info("*****Deleting user*****");
		Response response = UserEndPoints2.deleteUser(this.payload.getUsername());
		response.then().log().all();
		
		Assert.assertEquals(response.getStatusCode(), 200);
		logger.info("*****User is deleted*****");
	}
	
	@Test(priority = 5)
	public void loginTest() {
		
		Response response = UserEndPoints2.loginUser(this.payload.getUsername(), this.payload.getPassword());
		response.then().log().all();
	}
}
