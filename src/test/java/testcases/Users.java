package testcases;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;


import java.util.List;
import java.util.Properties;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import payloads.Payloads;
import pojo.User;
import routes.Routes;

public class Users extends Base {
	
	
	
	//   public static final String GET_ALL_USERS = "/users";
	@Test
	
	public void getAllsers() {
		
		given()
		.when()
			.get(Routes.GET_ALL_USERS)
		.then()
			.statusCode(200)
			.log().body()
			.contentType(ContentType.JSON)
			.body("size()",greaterThan(0));
	}
	
	
	
	//  public static final String GET_USER_BY_ID = "/users/{id}";
	
	
	@Test
	
	public void getUserByID() {
		
		int userID=config.getIntproperty("userId");
		given()
		.pathParams("id", userID)
		.when()
		.get(Routes.GET_PRODUCT_BY_ID)
		.then()
		.statusCode(200)
		.log().body()
		.body("id", equalTo(1));
	}
	//public static final String GET_USERS_WITH_LIMIT = "/users?limit={limit}";
	
	@Test
	
	public void GetUserwithLimit() {
		given()
		.pathParam("limit", 2)
		.when()
		.get(Routes.GET_USERS_WITH_LIMIT)
		.then()
		.statusCode(200)
		.body("size()", equalTo(2))
		.log().body();
	}
	
	//public static final String GET_USERS_SORTED = "/users?sort={order}";
	
	@Test
	public void getUserSorted() {
		
		Response response =given()
		.pathParam("order", "desc")
		.when()
		.get(Routes.GET_USERS_SORTED)
		.then()
		.statusCode(200)
		.extract().response();
		List<Integer> allID=response.jsonPath().getList("id", Integer.class);
		boolean orserStatus=isSortedinDes(allID);
		
		assertThat(orserStatus, is(true));
		
	}
	
	
	//  public static final String CREATE_USER = "/users";
	@Test
	
	public void creatUser() {
		
		User user=Payloads.userPayload();
		
		int userID=given()
		.contentType(ContentType.JSON)
		.body(user)
		.when()
		.post(Routes.CREATE_USER)
		.then()
		.log().body()
		.statusCode(201)
		.extract().jsonPath().getInt("id");
		
		System.out.println(userID);
	}
	
	
	// public static final String UPDATE_PRODUCT = "/products/{id}";
	
	@Test
	
	public void updateUser() {
User user=Payloads.userPayload();
		
int userID=config.getIntproperty("userId");
		given()
		.contentType(ContentType.JSON)
		.body(user)
		.pathParam("id", userID)
		.when()
		.put(Routes.UPDATE_USER)
		.then()
		.log().body();
		
	}

}
