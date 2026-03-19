package Practices1;


import org.json.JSONObject;
import org.json.JSONTokener;
import org.testng.annotations.Test;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;

import static io.restassured.RestAssured.*;

public class PostRequest {

    @Test // Post Request by external file data

    public void PostRequest() throws FileNotFoundException {
        File file = new File(".\\body.json"); //open the file
        FileReader fileReader = new FileReader(file); // read the file
        JSONTokener token = new JSONTokener(fileReader); // tokenize the file
        JSONObject data = new JSONObject(token);


        given()
                .contentType("application/json")
                .body(data.toString())


                .when()
                .post("https://jsonplaceholder.typicode.com/posts")

                .then()
                .statusCode(201)
                .log().all();


        ;

    }
}

