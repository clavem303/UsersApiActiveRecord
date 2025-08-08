package tech.clavem303;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;

@QuarkusTest
public class UserResourceTest {

    @Test
    public void testGetUsers() {
        given()
                .contentType("application/json")
                .body("""
                    {
                        "name": "Roy Fielding",
                        "email": "roy.fielding@rest.com"
                     }
                  """)
                .when()
                .post("/users")
                .then()
                .statusCode(200);

        given()
                .when()
                .get("/users")
                .then()
                .statusCode(200)
                .body("", hasSize(1))
                .body("[0].name", is("Roy Fielding"))
                .body("[0].email", is("roy.fielding@rest.com"));
    }

}
