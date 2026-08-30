package Day4;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.json.JSONArray;
import org.json.JSONObject;
//open the cmd -json-server store.json then run test case


public class ParsingJSONResponseData {
   
	//@Test(priority=1)
	void testJsonResponse()
	{
	    //Appoach1
	     
	    /*given()
	        .contentType("ContentType.JSON")
	        
	    .when()
	        .get("http://localhost:3000/book")

	    .then()
	        .statusCode(200)
	        //.header("Content-Type","application/json; charset=utf-8")
	        .body("[3].title",equalTo("The Lord of the Rings"));*/

		
		//Approach2         this approach has more advantages

		Response res= given()
		    .contentType(ContentType.JSON)

		.when()
		    .get("http://localhost:3000/book");

		Assert.assertEquals(res.getStatusCode(),200);   //validation 1
		//Assert.assertEquals(res.header("Content-Type"),"application/json; charset=utf-8");

		String bookname=res.jsonPath().get("[3].title").toString();
		Assert.assertEquals(bookname,"The Lord of the Rings");

			
		
	}
	
	
	
	@Test(priority=2)
	void testJsonResponseBodyData()
	{
	   
		Response res= given()
		    .contentType(ContentType.JSON)

		.when()
		    .get("http://localhost:3000/book");

		/*Assert.assertEquals(res.getStatusCode(),200);   //validation 1
		//Assert.assertEquals(res.header("Content-Type"),"application/json; charset=utf-8");

		String bookname=res.jsonPath().get("[3].title").toString();
		Assert.assertEquals(bookname,"The Lord of the Rings");*/
		


		// Converting response to JSON Array
	    JSONArray ja = new JSONArray(res.asString());

	    // Print all titles of books
	   /* for(int i = 0; i < ja.length(); i++)
	    {
	        String bookTitle = ja.getJSONObject(i).get("title").toString();
	        System.out.println(bookTitle);
	    }*/
		
	  //search for title of the book in json - validation 1
	    boolean status=false;

	    for(int i = 0; i < ja.length(); i++)
	    {
	        String bookTitle = ja.getJSONObject(i).get("title").toString();
	        System.out.println(bookTitle);
	        if(bookTitle.equals("The Lord of the Rings"))
	        {
	            status=true;
	            break;
	        }
	   
	    }
	    
	   Assert.assertEquals(status,true);
	    
	 //validate total price of books  - validation 2
	   double totalprice=0;
	   
	   for(int i = 0; i < ja.length(); i++)
	    {
	        String price = ja.getJSONObject(i).get("price").toString();
	        totalprice=totalprice+Double.parseDouble(price);
	    }
	   
	   System.out.println("total price of books is:"+ totalprice);
	   Assert.assertEquals(totalprice,526.0);
	    
	}

	
}
