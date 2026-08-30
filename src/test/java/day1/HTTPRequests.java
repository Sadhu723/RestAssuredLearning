package day1;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;

/*
 given()
    content type, set cookies, add auth, add param, set headers info etc....

 when()
    get, post, put, delete

 then()
    validate status code, extract response, extract headers cookies & response body....

 */

public class HTTPRequests {
	//Session 1: API Testing | RestAssured | Introduction | Environment Setup | HTTP Methods
	int id;
	
	 @Test(priority=1)
	    void getUsers()
	    {
	        given()
	              //.header("x-api-key", "reqres-free-v1") // ✅ Add this!

	        .when()
	            .get("https://reqres.in/api/users?page=2")
//	            .get("https://jsonplaceholder.typicode.com/users")


	        .then()
	            .statusCode(200)
	            .body("page", equalTo(2))
	            .log().all();
	    }
	 
	 @Test(priority=2)
	 void createUser()

	 {
		// HashMap<String, String> data = new HashMap<>();

	     HashMap data=new HashMap();
	     data.put("name","pavan");
	     data.put("job","trainer");


	     id=given()
	         .contentType("application/json")
	         .body(data)

	     .when()
	         .post("https://reqres.in/api/users")
	         .jsonPath().getInt("id");

	     //.then()
	     //  .statusCode(201)
	     //  .log().all();

	 }
	 
	 @Test(priority=3,dependsOnMethods= {"createUser"})
	 void updateUser()

	 {
		// HashMap<String, String> data = new HashMap<>();
	     HashMap data=new HashMap();
	     data.put("name","john");
	     data.put("job","teacher");


	     given()
	         .contentType("application/json")
	         .body(data)

	     .when()
	         .put("https://reqres.in/api/users/"+id)

	     .then()
	         .statusCode(200)
	         .log().all();

	 }

	 @Test(priority=4)
	 void deleteUser()

	 {
	     given()

	     .when()
	         .delete("https://reqres.in/api/users/"+id)

	     .then()
	         .statusCode(204)
	         .log().all();
	 }
	 
	 
	 
	 
	 
	 
}
