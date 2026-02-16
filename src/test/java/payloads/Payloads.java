package payloads;

import java.util.Random;

import com.github.javafaker.Faker;

import pojo.Address;
import pojo.Geolocation;
import pojo.Name;
import pojo.Product;
import pojo.User;

public class Payloads {
	
	private static final String categories[]= {"electronics", "furniture", "clothing", "books", "beauty"};
	private static final Random random=new Random();
	private static final Faker data =new Faker();
	// products 
	
	public static Product productPayload() {
		String productName=data.commerce().productName();
	double productPrice=Double.parseDouble(data.commerce().price())	;
	String description=data.lorem().sentence();
	String imageUrl="https://i.pravatar.cc/100";
	String category=   categories[random.nextInt(categories.length)];
	
	
	return new Product(productName, productPrice, description, imageUrl, category);
		
		
	}
	
	
	// user payload .....
	
	
	public static User userPayload() {
		
		//Generic user 
		
		String emailAddress=data.internet().emailAddress();
		String userName=data.name().username();
		String password=data.internet().password();
		
		//name
		
	  String firstName=data.name().firstName();
	  String lastName=data.name().lastName();
	  
	  Name name=new Name(firstName, lastName);
	  
	  //Geolocation
	  String latitude=data.address().latitude();
	  String longitude=data.address().longitude();
	  Geolocation geolocation=new Geolocation(latitude, longitude);
	  
	  String city=data.address().cityName();
	  String street=data.address().streetName();
	  int number=random.nextInt(100);
	  String zipcode=data.address().zipCode();
	  
	  //Address
	  
	  Address adress=new Address(city, street, number, zipcode, geolocation);
	  
	  String phone=data.phoneNumber().cellPhone();
	  
	  
		
	  User u=new User(emailAddress, userName, password, name, adress, phone);
	  
	  return u;
	}
	

}
