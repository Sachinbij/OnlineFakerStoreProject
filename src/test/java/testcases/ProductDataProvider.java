package testcases;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import java.util.Map;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import payloads.Payloads;
import pojo.Product;
import routes.Routes;
import utils.DataProviders;

public class ProductDataProvider extends Base {
	
	
	@Test(dataProvider = "jsonDataProvider", dataProviderClass = DataProviders.class)
	
	public void creatMultipleProducts(Map<String,String> data) {
		
		String title=data.get("title");
		 double price=Double.parseDouble( data.get("price"));
		 String description=data.get("description");
		String image= data.get("image");
		String category=data.get("category");
		
		
		Product prod=new Product(title, price, description, image, category);
		
		int prodId=given()
		.contentType(ContentType.JSON)
		.body(prod)
		.when()
		.post(Routes.CREATE_PRODUCT)
		.then()
		.statusCode(201)
		.body("category",equalTo(prod.getCategory()))
		.log().body()
		.extract().response().jsonPath().getInt("id");
		
		
		
		//DELETE_PRODUCT = "/products/{id}";
		
		given()
		.pathParam("id", prodId)
		.when()
		.delete(Routes.DELETE_PRODUCT)
		.then().statusCode(200);
		
		
	}

}
