package org.example;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class APITest extends BaseTest {

    @Test
    public void getUsersList() {

        Response response =
                given()
                        .when()
                        .get("/api/users?page=2")
                        .then()
                        .statusCode(200)
                        .extract().response();

        int page = response.jsonPath().getInt("page");

        Assert.assertEquals(page, 2);
    }

    @Test
    public void createUser() {

        String body = "{ \"name\": \"Vasil\", \"job\": \"QA Engineer\" }";

        String name =
                given()
                        .header("Content-Type","application/json")
                        .body(body)
                        .when()
                        .post("/users")
                        .then()
                        .statusCode(201)
                        .extract()
                        .jsonPath()
                        .getString("name");

        Assert.assertEquals(name,"Vasil");
    }

    @Test
    public void updateUser() {

        String body = "{ \"name\": \"Vasil\", \"job\": \"Senior QA\" }";

        String job =
                given()
                        .header("Content-Type","application/json")
                        .body(body)
                        .when()
                        .put("/users/2")
                        .then()
                        .statusCode(200)
                        .extract()
                        .jsonPath()
                        .getString("job");

        Assert.assertEquals(job,"Senior QA");
    }

    @Test
    public void deleteUser() {

        given()
                .when()
                .delete("/users/2")
                .then()
                .statusCode(204);
    }
}
