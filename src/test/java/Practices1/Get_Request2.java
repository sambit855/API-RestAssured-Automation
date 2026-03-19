package Practices1;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class Get_Request2 {

    @Test
    public void getRequest() {

        given()


                .when()
                .get("https://jsonplaceholder.typicode.com/posts")

                .then()
                .statusCode(200)
                .log().all();

    }


  //  @Test
    public void postRequest()
    {
        given() // creating post request with external file
                .when()
                .post("https://jsonplaceholder.typicode.com/posts/1/comments")

                .then();
    }


}

