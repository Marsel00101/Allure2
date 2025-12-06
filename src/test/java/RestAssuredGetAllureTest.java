import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.Before;
import org.junit.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class RestAssuredGetAllureTest {

    String bearerToken = "сюда_впиши_свой_токен";

    @Before
    public void setUp() {
        RestAssured.baseURI = "https://qa-mesto.praktikum-services.ru";
    }

    @Test
    public void getMyInfoStatusCode() {
        given()
                .auth().oauth2(bearerToken)
                .get("/api/users/me")
                .then().statusCode(200);
    }

    @Test
    public void checkUserName() {
        given()
                .auth().oauth2("eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJfaWQiOiI2OTMyZjBkMDU5M2Q5MTAwM2Q1MzMxMWUiLCJpYXQiOjE3NjQ5NDYyNDgsImV4cCI6MTc2NTU1MTA0OH0.BzJbO8KxH7tPmhHWsD2q5cza8fyRPLaZQPdbCt3X5XE"   )
                .get("/api/users/me")
                .then().assertThat().body("data.name",equalTo("spb-mars@mail.ru"));
    }

    @Test
    public void checkUserNameAndPrintResponseBody() {

        Response response =given().auth().oauth2("eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJfaWQiOiI2OTMyZjBkMDU5M2Q5MTAwM2Q1MzMxMWUiLCJpYXQiOjE3NjQ5NDYyNDgsImV4cCI6MTc2NTU1MTA0OH0.BzJbO8KxH7tPmhHWsD2q5cza8fyRPLaZQPdbCt3X5XE").get("/api/users/me");
        // отправили запрос и сохранили ответ в переменную response - экземпляр класса Response

        response.then().assertThat().body("data.name",equalTo("spb-mars@mail.ru"));
        // проверили, что в теле ответа ключу name соответствует нужное имя пользователя

        System.out.println(response.body().asString()); // вывели тело ответа на экран

    }

} 