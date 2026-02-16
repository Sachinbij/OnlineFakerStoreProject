package testcases;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.greaterThan;

import org.testng.annotations.Test;

import io.restassured.module.jsv.JsonSchemaValidator;
import routes.Routes;
import utils.ConfigReader;

public class SchemaValidation extends Base {

	
	@Test
	public void validateProduct() {
		
		ConfigReader co=new ConfigReader();
		int productId=co.getIntproperty("productId");
		
		given()
		.pathParam("id", productId)
		.when()
		.get(Routes.GET_PRODUCT_BY_ID)
		.then()
		.statusCode(200)
		.log().body()
		.body(JsonSchemaValidator.matchesJsonSchemaInClasspath("product.json"));
	
	}
}
