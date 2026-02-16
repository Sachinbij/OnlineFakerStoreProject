package testcases;
import static io.restassured.RestAssured.given;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import static org.hamcrest.MatcherAssert.assertThat;


import java.util.List;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import payloads.Payloads;
import pojo.Product;
import routes.Routes;
import utils.ConfigReader;

public class ProductTests extends Base {
	
	
	
	//retrve all the products
	
	@Test
	
	public void testGetallProducts() {
		given()
		.when()
		.get(Routes.GET_ALL_PRODUCTS)
		.then()
		.statusCode(200)
		.body("size()", greaterThan(0))
		.log().body();
		System.out.println("-------------------------- END ------------------------------------------");
		
	}
	
	
	
	//test to get the product by pathparams  GET_PRODUCT_BY_ID = "/products/{id}";
	
	@Test
	
	public void testGetTheSpecificprduct() {
		ConfigReader co=new ConfigReader();
		int productId=co.getIntproperty("productId");
		
		given()
		.pathParam("id", productId)
		.when()
		.get(Routes.GET_PRODUCT_BY_ID)
		.then()
		.statusCode(200)
		.log().body();
	}
	
	//GET_PRODUCTS_WITH_LIMIT = "/products?limit={limit}";
	@Test
	public void TestGetlimProduct() {
		given()
		.pathParam("limit", 1)
		//.queryParam("limit", 1)   only if the request URL was /products
		.when()
		.get(Routes.GET_PRODUCTS_WITH_LIMIT)
		.then()
		.body("size()", equalTo(1))
		.statusCode(200)
		.log().body();
	}
	
	// GET_PRODUCTS_SORTED = "/products?sort={order}";
	
	@Test
	
	public void getProductinDesOrder() {
		
	Response	response=given()
		.pathParam("order", "desc")
		.when()
		.get(Routes.GET_PRODUCTS_SORTED)
		.then()
		.statusCode(200)
		.extract().response();
	
	List<Integer> products=response.jsonPath().getList("id", Integer.class);
     assertThat(isSortedinDes(products),is(true));
     
   
	
	
	}
	
@Test
	
	public void getProductinAscOrder() {
		
	Response	response=given()
		.pathParam("order", "asc")
		.when()
		.get(Routes.GET_PRODUCTS_SORTED)
		.then()
		.statusCode(200)
		.log().body()
		.extract().response();
		
	
	List<Integer> products=response.jsonPath().getList("id", Integer.class);
     assertThat(isSortedinASC(products),is(true));
     
   
	
	
	}


// GET_ALL_CATEGORIES = "/products/categories";


@Test
public void testGetAllTheCategories() {
	
	given()
	.when()
	.get(Routes.GET_ALL_CATEGORIES)
	.then()
	.statusCode(200)
	.body("size()", greaterThan(0))
	.log().body();
}


//GET_PRODUCTS_BY_CATEGORY = "/products/category/{category}";

@Test

public void testGETPRODUCTSBYCATEGORY() {
	given()
	.pathParam("category", "electronics")
	.when()
	.get(Routes.GET_PRODUCTS_BY_CATEGORY)
	.then()
	.body("category", everyItem(notNullValue()))
	.body("category", everyItem(equalTo("electronics")))
	.log().body();
} 




// CREATE_PRODUCT = "/products";
@Test

public void testCreatProduct() {
	Product prod=Payloads.productPayload();
	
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
	
	
}



//UPDATE_PRODUCT = "/products/{id}";
@Test

public void testUpdateProduct() {
	
	ConfigReader t=new ConfigReader();
	int pid=t.getIntproperty("productId");
	Product pro=Payloads.productPayload();
	given()
	.contentType(ContentType.JSON)
	.body(pro)
	.pathParam("id", pid)
	.when()
	.put(Routes.UPDATE_PRODUCT)
	.then()
	.log().body();
}




// DELETE_PRODUCT = "/products/{id}";
@Test

public void testDeleteProduct() {
	ConfigReader t=new ConfigReader();
	int pid=t.getIntproperty("productId");
	given()
	.pathParam("id", pid)
	.when()
	.delete(Routes.DELETE_PRODUCT)
	.then()
	.log().all()
	.statusCode(200);
}
	
	

}
