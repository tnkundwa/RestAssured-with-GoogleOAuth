package googleOauth2.api.applicationApi;

import googleOauth2.api.RestResource;
import io.restassured.response.Response;
import pojo.EmailBody;
import pojo.Example;
import pojo.MessageRequest;
import pojo.SentEmailRes;

import java.util.Base64;

import static googleOauth2.api.Routes.USERS;
import static googleOauth2.api.SpecBuilder.getRequestSpec;
import static googleOauth2.api.SpecBuilder.getResponseSpec;
import static io.restassured.RestAssured.given;


//these are specific to the email i was trying to get
public class EmailsApi {

    public static SentEmailRes send(EmailBody  email){

//        EmailBody email = new EmailBody("tnkundwa9@gmail.com", "toussaintnkundwa@gmail.com", "Testing the second Email", "Sending this form the the other side of the Gmail API but now using the POJO shittt!");
//
//        return RestResource.send(email, "tnkundwa9@gmail.com");

        String mimeString = email.getFormattedMime();
        String baseUrlEncoding = Base64.getUrlEncoder().encodeToString(mimeString.getBytes());

        MessageRequest requestPayload = new MessageRequest(baseUrlEncoding);

        return given(getRequestSpec()).
                body(requestPayload).
            when().
//                post("/users/{userid}/messages/send").
                post(USERS + "/{userid}/messages/send").
            then().
                spec(getResponseSpec()).
                extract().as(SentEmailRes.class);
    }

    public static Example get(String messageId){
//        return RestResource.get("19d90106954b9031", "tnkundwa9@gmail.com");
                return given(getRequestSpec()).
                        pathParams("id", messageId).
                    when().
                        get("users/{userid}/messages/{id}").
                    then().
                        spec(getResponseSpec()).
                        extract().as(Example.class);
    }

}
