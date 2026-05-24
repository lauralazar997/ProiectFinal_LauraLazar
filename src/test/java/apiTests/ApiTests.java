package apiTests;

import config.TestConfig;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.annotations.Test;
import io.restassured.http.ContentType;
import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.notNullValue;
import static org.hamcrest.core.IsEqual.equalTo;

public class ApiTests {

//Test1
    //test care face un GET - request de date si obtine status code 200 - success


    //Test case
    //Efectueaza un request GET pe URL-ul "https://reqres.in"
    //Verifica daca status code este 200

    @Test
    @Feature("ReqRes API")
    @Severity(SeverityLevel.CRITICAL)
    public void statusCodeTest() {
        given()
                .when()
                .get(TestConfig.REQRES_DOMAIN)
                .then()
                .statusCode(200);
    }

//Test2
    //Test case
    //Efectueaza un request GET pe URL-ul "https://reqres.in/health"
    //Verifica daca request-ul s-a efectuat cu succes si in body, "Status" este "healthy"

    //Expected results:
    //Status code este 200
    //In body, "Status" este "healthy"

    @Test
    @Feature("ReqRes API")
    @Severity(SeverityLevel.CRITICAL)
    public void healthCheckTest() {
        given()
                .when()
                .get(TestConfig.REQRES_DOMAIN + TestConfig.HEALTH_ENDPOINT)
                .then()
                .statusCode(200)
                .body("status", equalTo("healthy"));
    }


// Test3
    //test care creeaza un user cu API.KEY obtinut prin crearea in prealabil a unui cont real
    //cu datele mele pe site - si apoi apelat din config reader
    //verifica dupa POST daca s-a efectuat cu succes si daca ID-ul returnat nu este null

    //Test case
    //Seteaza URL-ul
    //Adauga request header x-api-key
    //Seteaza content type ca JSON
    //Trimite un request POST la "https://reqres.in/api/users"
    //Verifica status code si id-ul sa nu fie null

    //Expected result:
    //Status code este 201
    //Body-ul contine name = Laura, job = QA Analyst
    //id nu este null
    @Test
    @Feature("ReqRes API")
    @Severity(SeverityLevel.CRITICAL)
    public void createUserTest() {

        String requestBody = """
            {
                "name": "Laura",
                "job": "QA Analyst"
            }
            """;

        given()
                .baseUri(TestConfig.REQRES_DOMAIN)
                .header("x-api-key", TestConfig.API_KEY)
                .contentType(ContentType.JSON)
                .body(requestBody)

                .when()
                .post(TestConfig.USERS_ENDPOINT)

                .then()
                .log().all()                       //afișeaza in consola raspunsul complet
                .statusCode(201)
                .body("id", notNullValue());
    }


    //test care sterge un user si verifica status Code 204 - "No Content" care inseamna ca operatiunea s-a efectuat cu succes

    //Test case
    //Seteaza URL-ul
    //Adauga request header x-api-key
    //Trimite un request DELETE la "https://reqres.in/api/users/2"
    //Verifica status code sa fie 204

    //Expected result:
    //Status code este 204 - userul a fost sters cu succes

    @Test
    @Feature("ReqRes API")
    @Severity(SeverityLevel.CRITICAL)
    public void deleteUserTest() {

        given()
                .baseUri(TestConfig.REQRES_DOMAIN)
                .header("x-api-key", TestConfig.API_KEY)

                .when()
                .delete(TestConfig.USERS_ENDPOINT + "/2")

                .then()
                .statusCode(204);
    }

    //test care face un POST prin care trimite e-mail si password stocate in ConfigReader
    //verifica daca s-a efectuat cu succes request-ul - statusCode 200
    //verifica daca valoarea "token" din body nu este null


    //Test case
    //Seteaza URL-ul
    //Adauga request header x-api-key
    //Seteaza content type ca JSON
    //Trimite un request POST la "https://reqres.in/api/login" cu username si parola
    //Verifica status code si "token" din body sa nu fie null

    //Expected result:
    //Status code este 200 - login successful
    //"token" din body nu este null
    @Test
    @Feature("ReqRes API")
    @Severity(SeverityLevel.CRITICAL)
    public void loginTest() {

        String requestBody = "{\n" +
                "\"email\": \"" + TestConfig.TEST_EMAIL + "\",\n" +
                "\"password\": \"" + TestConfig.TEST_PASSWORD + "\"\n" +
                "}";

        given()
                .baseUri(TestConfig.REQRES_DOMAIN)
                .header("x-api-key", TestConfig.API_KEY)
                .contentType(ContentType.JSON)
                .body(requestBody)

                .when()
                .post(TestConfig.LOGIN_ENDPOINT)

                .then()
                .statusCode(200)
                .body("token", notNullValue());
    }

}



