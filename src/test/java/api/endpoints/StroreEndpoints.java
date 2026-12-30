package api.endpoints;

import static io.restassured.RestAssured.given;

import java.util.ResourceBundle;

import api.payload.Store;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class StroreEndpoints {
	static ResourceBundle getUrl() {
		ResourceBundle store_routes = ResourceBundle.getBundle("resources");
		return store_routes;
	}

	public static Response getPetInventory() {
		String getInventory = getUrl().getString("get_inventories");

		Response response = given().accept(ContentType.JSON).when().get(getInventory);

		return response;
	}

	public static Response getOrder(int orderId) {
		String get_orderById = getUrl().getString("get_order_byId");
		Response response = given().pathParam("orderId", orderId).when().get(get_orderById);

		return response;
	}

	public static Response deleteOrderById(int orderId) {
		String delete_order = getUrl().getString("delete_order_byID");
		Response response = given().contentType(ContentType.JSON).pathParam("orderId", orderId).when()
				.delete(delete_order);
		return response;
	}
	
	public static Response generatePetOrder(Store payload) {
		String post_order = getUrl().getString("post_placeOrder");
		
		Response response = given().contentType(ContentType.JSON).accept(ContentType.JSON).body(payload).when().post(post_order);
		return response;
	}
}
