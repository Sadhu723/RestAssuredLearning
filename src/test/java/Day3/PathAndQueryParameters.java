package Day3;


import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;

public class PathAndQueryParameters {
	//https://reqres.in/api/users?page=2&id=5


    @Test
    void testQueryAndPathParameters()

    {
        given()
            .pathParam("mypath","users")    // path parameters
            .queryParam("page",2)  // query parameter
            .queryParam("id",5)  // query parameters  //we dont need to mention queryParam in body it will automatically take it

        .when()
            .get("https://reqres.in/api/{mypath}")

        .then()
            .statusCode(200)
            .log().all();

    }
}
