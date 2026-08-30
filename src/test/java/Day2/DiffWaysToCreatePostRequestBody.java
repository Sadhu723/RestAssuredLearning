package Day2;
//Session 2: API Testing | RestAssured | Creating Post Request Payloads in Multiple Ways


import org.json.JSONTokener;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.HashMap;

//open the cmd -json-server students.json then run test case

import org.json.JSONObject;

/*
Different ways to create POST request body
1) Post request body using Hashmap
2) Post request body creation using using Org.JSON
3) Post request body creation using POJO class
4) Post request using external json file data
*/

import org.testng.annotations.Test;


public class DiffWaysToCreatePostRequestBody {
	 String id; 
	 
	 
	// 1 .Post request body using Hashmap
	//@Test(priority=1)
	void testPostusingHashMap()

	{

	    HashMap<String, Object> data=new HashMap<>();

	    data.put("name","Scott");
	    data.put("location","France");
	    data.put("phone","123456");

	    String courseArr[]= {"C","C++"};
	    data.put("courses", courseArr);

	     id =

	    given()
	        .contentType("application/json")
	        .body(data)

	    .when()
	        	.post("http://localhost:3000/students") 

	        .then()
	        .statusCode(201)
	        .body("name",equalTo("Scott"))
	        .body("location",equalTo("France"))
	        .body("phone",equalTo("123456"))
	        .body("courses[0]",equalTo("C"))
	        .body("courses[1]",equalTo("C++"))
	        //.header("Content-Type","application/json; charset=utf-8")
	        .extract()
	        .path("id");
	    
	    System.out.println("Generated ID: " + id);

    }
	
	
	//2) Post request body using org.json libray

	//@Test(priority=1)
	void testPostusingJsonLibrary()

	{
		JSONObject data=new JSONObject();

		data.put("name","Scott");
		data.put("location","France");
		data.put("phone","123456");

		String coursesArr[]= {"C","C++"};
		data.put("courses",coursesArr);


	     id =

	    given()
	        .contentType("application/json")
	        .body(data.toString())   // when u using org.json u need to convert data into string using toString()

	    .when()
	        	.post("http://localhost:3000/students") 

	        .then()
	        .statusCode(201)
	        .body("name",equalTo("Scott"))
	        .body("location",equalTo("France"))
	        .body("phone",equalTo("123456"))
	        .body("courses[0]",equalTo("C"))
	        .body("courses[1]",equalTo("C++"))
	        //.header("Content-Type","application/json; charset=utf-8")
	        .extract()
	        .path("id");
	    
	    System.out.println("Generated ID: " + id);

   }


	//3) Post request body using Pojo class

		//@Test(priority=1)
		void testPostusingPOJO()

		{
			Pojo_postrequest data=new Pojo_postrequest();

			data.setName("Scott");
			data.setLocation("France");
			data.setPhone("123456");
			String coursesArr[]= {"C","C++"};
			data.setCourses(coursesArr);

		     id =

		    given() 
		        .contentType("application/json")
		        .body(data)

		    .when()
		        	.post("http://localhost:3000/students") 

		        .then()
		        .statusCode(201)
		        .body("name",equalTo("Scott"))
		        .body("location",equalTo("France"))
		        .body("phone",equalTo("123456"))
		        .body("courses[0]",equalTo("C"))
		        .body("courses[1]",equalTo("C++"))
		        //.header("Content-Type","application/json; charset=utf-8")
		        .extract()
		        .path("id");
		    
		    System.out.println("Generated ID: " + id);

	   }

	
		//4) Post request body using External json file

		@Test(priority=1)
		void testPostusingExternalJsonFile() throws FileNotFoundException

		{
			File f=new File(".\\body.json");
			FileReader fr=new FileReader(f);      // Open the file to read it
			JSONTokener jt=new JSONTokener(fr);  //Read the text inside as JSON
			JSONObject data=new JSONObject(jt);  //Store it as a JSON Object
			
			
			id =

		    given() 
		        .contentType("application/json")
		        .body(data.toString())

		    .when()
		        	.post("http://localhost:3000/students") 

		        .then()
		        .statusCode(201)
		        .body("name",equalTo("Scott"))
		        .body("location",equalTo("France"))
		        .body("phone",equalTo("123456"))
		        .body("courses[0]",equalTo("C"))
		        .body("courses[1]",equalTo("C++"))
		        //.header("Content-Type","application/json; charset=utf-8")
		        .extract()
		        .path("id");
		    
		    System.out.println("Generated ID: " + id);

	   }


		
	
	
	
	//deleting student record
	@Test(priority=2)
	void testDelete()

	{
	    given()

	    .when()
	        .delete("http://localhost:3000/students/" +id)

	    .then()
	        .statusCode(200);

	}
	


}



