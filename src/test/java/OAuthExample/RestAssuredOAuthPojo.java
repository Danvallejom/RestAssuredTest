package OAuthExample;

import io.restassured.path.json.JsonPath;
import org.testng.Assert;
import org.testng.annotations.Test;
import pojoClasses.Api;
import pojoClasses.GetCourse;
import pojoClasses.WebAutomation;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static io.restassured.RestAssured.given;

public class RestAssuredOAuthPojo {


    @Test
    public void getCourseDetailsOAuth() {

        String[] courseTitles = {"Selenium Webdriver Java", "Cypress", "Protractordsg"};//ESTO LO VAMOS A UTILIZAR PARA COMPARAR
        //RestAssured.baseURI = "https://rahulshettyacademy.com";

        String response = given().formParams("client_id", "692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com")
                .formParams("client_secret", "erZOWM9g3UtwNRj340YYaK_W")
                .formParams("grant_type", "client_credentials")
                .formParams("scope", "trust")//ESTE ES OPCIONAL NO SIEMPRE SE PIDE DEPENDE DEL CONTRATO DE LA API LOS TRES ANTERIORES SI SON OBLIGATORIOS
                .when().log().all()
                .post("https://rahulshettyacademy.com/oauthapi/oauth2/resourceOwner/token").asString();//YO PUEDO INDICARLE DIRECTAMENTE LA URL TOTAL AQUI SIN DEFINIR LA BASE PREVIAMENTE

        System.out.println("THIS IS THE RESPONSE " + response);
        JsonPath jsonPath = new JsonPath(response);
        String accessToken = jsonPath.getString("access_token");

//        String responseCourseDetails = given().queryParams("access_token", accessToken)
//                .when().log().all()
//                .get("https://rahulshettyacademy.com/oauthapi/getCourseDetails").asString();

        //System.out.println("THIS IS THE RESPONSE COURSES DETAILS " + responseCourseDetails);
        //SI SE QUIERE DESERIALIZAR EL JSON
        GetCourse responseCourseDetails = given().queryParams("access_token", accessToken)
                .when().log().all()
                .get("https://rahulshettyacademy.com/oauthapi/getCourseDetails").as(GetCourse.class);


        System.out.println("ESTE ES EL API CON TITULO Y PRICE DEL SEGUNDO "
                + responseCourseDetails.getCourses().getApi().get(1).getCourseTitle()
                + responseCourseDetails.getCourses().getApi().get(1).getPrice());
        System.out.println("ESTE ES EL LINKEDIN " + responseCourseDetails.getLinkedIn());
        System.out.println("ESTE ES EL INSTRUCTOR " + responseCourseDetails.getInstructor());
        List<Api> apiCourses = responseCourseDetails.getCourses().getApi();
        for (Api apiCours : apiCourses) {
            if (apiCours.getCourseTitle().equalsIgnoreCase("SoapUI Webservices testing")) {
                System.out.println("PRICE BUSCADO " + apiCours.getPrice());
            }
        }

        List<WebAutomation> webAutomationsTitleList = responseCourseDetails.getCourses().getWebAutomation();



        ArrayList<String> array = new ArrayList<>();
        for (WebAutomation webAutomationsTitle : webAutomationsTitleList) {
            System.out.println("TITLE " + webAutomationsTitle.getCourseTitle());
            array.add(webAutomationsTitle.getCourseTitle());
        }
        List<String> expectedList = Arrays.asList(courseTitles);
        Assert.assertEquals(expectedList, array);

    }

}





