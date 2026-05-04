package com.example;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class CalculatorApiTest {

    @BeforeClass
    public void setUp() {
        RestAssured.baseURI = "http://localhost";
        RestAssured.port = 8080;
    }

    @DataProvider(name = "calculatorApis")
    public Object[][] calculatorApis() {
        return new Object[][] {
                {"/api/calculate/sum", 1, 3, 4},
                {"/api/calculate/diff", 5, 3, 2},
                {"/api/calculate/multiple", 5, 3, 15}
        };
    }

    @Test(dataProvider = "calculatorApis")
    public void calculatorApiShouldReturnExpectedResult(String path, int a, int b, int expectedResult) {
        Response response = RestAssured
                .given()
                .queryParam("a", a)
                .queryParam("b", b)
                .when()
                .get(path)
                .then()
                .statusCode(200)
                .extract()
                .response();

        Assert.assertEquals(extractResult(response), expectedResult, "Unexpected result for " + path);
    }

    private int extractResult(Response response) {
        String responseBody = response.asString().trim();
        if (responseBody.matches("-?\\d+")) {
            return Integer.parseInt(responseBody);
        }

        for (String field : new String[] {"result", "value", "answer"}) {
            Integer result = response.jsonPath().getObject(field, Integer.class);
            if (result != null) {
                return result;
            }
        }

        Assert.fail("Response does not contain a numeric result: " + responseBody);
        return 0;
    }
}
