package googleOauth2.api;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import static googleOauth2.api.TokenManager.getToken;

public class SpecBuilder {

    //now you can use the updated token value but here it's still hard coded so keep this in mind
    static String access_token = getToken();


    public static RequestSpecification getRequestSpec() {
        RequestSpecBuilder requestSpecBuilder = new RequestSpecBuilder();
        requestSpecBuilder.setBaseUri("https://gmail.googleapis.com");
        //another more convinient way
//        requestSpecBuilder.setAuth(RestAssured.oauth2(access_token));
        requestSpecBuilder.addHeader("Authorization", "Bearer " + access_token);
        requestSpecBuilder.setBasePath("/gmail/v1");
        requestSpecBuilder.addPathParam("userid", "tnkundwa9@gmail.com");
        requestSpecBuilder.setContentType(ContentType.JSON);
        //some allure report shit
        requestSpecBuilder.addFilter(new AllureRestAssured());
        requestSpecBuilder.log(LogDetail.ALL);
        return requestSpecBuilder.build();
    }

    // this is specifically for the tests that use the other api like the renew token test
    public static RequestSpecification getAccountRequestSpec() {
        RequestSpecBuilder requestSpecBuilder = new RequestSpecBuilder();
        requestSpecBuilder.setBaseUri("https://oauth2.googleapis.com");
        requestSpecBuilder.setContentType(ContentType.URLENC);
        requestSpecBuilder.addFilter(new AllureRestAssured());
        requestSpecBuilder.log(LogDetail.ALL);
        return requestSpecBuilder.build();
    }

    public static ResponseSpecification getResponseSpec() {
        ResponseSpecBuilder responseSpecBuilder = new ResponseSpecBuilder();
        responseSpecBuilder.expectStatusCode(200);
        responseSpecBuilder.expectContentType(ContentType.JSON);
        responseSpecBuilder.log(LogDetail.ALL);
        return responseSpecBuilder.build();
    }
}
