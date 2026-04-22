package googleOauth2.api;

import googleOauth2.utils.ConfigLoader;
import io.github.cdimascio.dotenv.Dotenv;
import io.restassured.response.Response;

import java.time.Instant;
import java.util.HashMap;

import static io.restassured.RestAssured.given;

public class TokenManager {
    private static String access_token;
    private static Instant expiry_time;

    public synchronized static String getToken(){
        try{
            if (access_token == null || Instant.now().isAfter(expiry_time)){
                System.out.println("Renewing the token ...");
                Response response = renewToken();
                access_token = response.path("access_token");
                int expiryDurationInSec = response.path("expires_in");
                expiry_time = Instant.now().plusSeconds(expiryDurationInSec - 300);
            } else {
                System.out.println("Token is still good to use!");
            }
        } catch (Exception e){
            throw new RuntimeException("Failed to renew token!", e);
        }
        return access_token;
    }

    private static Response renewToken(){
        Dotenv dotenv = Dotenv.load();

        HashMap<String, String> formParams = new HashMap<>();
//        formParams.put("client_id", "here");
//        formParams.put("client_secret", "here");
//        formParams.put("refresh_token", "here");
//        formParams.put("grant_type", "client_credentials");
        formParams.put("client_id", ConfigLoader.getInstance().getClientId());
        formParams.put("client_secret", dotenv.get("CLIENT_SECRET"));
        formParams.put("refresh_token", dotenv.get("REFRESH_TOKEN"));
        formParams.put("grant_type", ConfigLoader.getInstance().getGrantType());

//        Response response =
//                given().
//                    baseUri("").
//                    contentType(ContentType.URLENC).
//                    formParams(formParams).
//                    log().all().
//                when().
//                    post("/oauth/token").
//                then().
//                    spec(getResponseSpec()).
//                    extract().
//                    response();
        Response response = RestResource.postAccount(formParams);
        if(response.statusCode() != 200){
            throw new RuntimeException("Failed : Renew Token Failed "+ response.statusCode());
        }
        return response;
    }
}
