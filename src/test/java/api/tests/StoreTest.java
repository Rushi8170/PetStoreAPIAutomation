package api.tests;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import static org.hamcrest.Matchers.*;



import api.endpoints.StroreEndpoints;
import api.payload.Store;
import api.utilities.DataProviders;
import io.restassured.response.Response;

public class StoreTest {

	Faker faker;
	Store payload;
	public Logger logger = LogManager.getLogger(this.getClass());

	@BeforeClass
	public void setUp() {
		faker = new Faker();
		payload = new Store();
		
		payload.setId(faker.idNumber().hashCode());
		payload.setPetId(faker.idNumber().hashCode());
		payload.setQuantity(faker.number().hashCode());
	}
	
	@Test
	public void getPetInventory() {
		Response response = StroreEndpoints.getPetInventory();
		response.then().log().all().contentType("application/json").body("size()", greaterThan(0));
		logger.info("Getting Pets from inventory");
		Assert.assertEquals(response.getStatusCode(), 200);
		logger.info("Successfully validated pet inventory response and assertions.");
	}

	@Test(invocationCount = 3)
	public void getOrderById() {
		int orderId = 2;
		Response response = StroreEndpoints.getOrder(orderId);

		response.then().log().all();
		logger.info("Getting order by ID: " + orderId);
		
		Assert.assertEquals(response.getStatusCode(), 200);
		response.then()
		.contentType("application/json")
		.body("id", equalTo(orderId))
		.body("status", notNullValue());

	}
	
	@Test
	public void deleteOrderById() {
		int orderid = 5;
		Response response = StroreEndpoints.deleteOrderById(orderid);
		response.then().log().all();
		
		logger.info("Deletin order by id: " + orderid);
		Assert.assertEquals(response.getStatusCode(), 404);
		response.then()
		.contentType("application/json")
		.body("code", equalTo(404));
	}
	
	@Test
	public void generatePetOrder() {
		
		Store payload = new Store();
		payload.setId(faker.idNumber().hashCode());
		payload.setPetId(faker.number().hashCode());
		payload.setQuantity(2);
		payload.setStatus("placed");
		payload.setComplete(true);
		
		Response response = StroreEndpoints.generatePetOrder(payload);
		response.then().log().all();
	}
	
	@Test(dataProvider = "PetStoreData", dataProviderClass = DataProviders.class)
	public void petOrder(String id, String petId, String quantity) {
		Store payload = new Store();
		payload.setId(Integer.parseInt(id));
		payload.setPetId(Integer.parseInt(petId));
		payload.setQuantity(Integer.parseInt(quantity));
		
		Response response = StroreEndpoints.generatePetOrder(payload);
		response.then().log().all();
	}
	
}
