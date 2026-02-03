package JiraApiAutomation;

import files.Payload;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

import static io.restassured.RestAssured.given;

public class BugTest {


    @Test
    public void createBugJiraFromJsonString() {
        RestAssured.baseURI = "https://danielvallejomerino1-1769783571919.atlassian.net";

        String createIssueResponse = given().log().all().header("Content-Type","application/json")
                .header("Authorization","Basic ZGFuaWVsdmFsbGVqb21lcmlubzFAZ21haWwuY29tOkFUQVRUM3hGZkdGMHhNSkpwT"
                        + "XduXzNuYUtDRlBaekJPdGpkZ1B0eHRGT0dKRGltSjg4YnJlUVF3Z1ZoeUVMWGtzamUyQ2wwX2lSLVVnZDhFMmo3U3BO"
                        + "XzV4eGRMcXB3ZDdWUUFMeFhIOTR6ZzUtV25wR3VxbEVBRUxzSUtDd0N1UjZPM0VVaXQ0em12dzB5cnNLRjhobGdzTH"
                        + "JpUnU4YnZWdzZuU3dzNzFta2FXN05xUmJDRVprZz1FNzM3Rjk5OA==")
                .body(Payload.createIssueJira())
                .when().post("rest/api/3/issue")
                .then().log().all().assertThat().statusCode(201)
                .contentType("application/json").extract().response().asString();

        JsonPath jsonPath = new JsonPath(createIssueResponse);
        String issueId = jsonPath.get("id");
        System.out.println("ISSUE ID " + issueId);
    }


    @Test
    public void createBugJiraFromJsonFile() throws IOException {

        RestAssured.baseURI = "https://danielvallejomerino1-1769783571919.atlassian.net";

        String payload = new String(Files.readAllBytes(Paths.get("src/test/resources/files/createIssue.json")));

        String createIssueResponse = given().log().all().header("Content-Type","application/json")
                .header("Authorization","Basic ZGFuaWVsdmFsbGVqb21lcmlubzFAZ21haWwuY29tOkFUQVRUM3hGZkdGMHhNSkpwT"
                        + "XduXzNuYUtDRlBaekJPdGpkZ1B0eHRGT0dKRGltSjg4YnJlUVF3Z1ZoeUVMWGtzamUyQ2wwX2lSLVVnZDhFMmo3U3BO"
                        + "XzV4eGRMcXB3ZDdWUUFMeFhIOTR6ZzUtV25wR3VxbEVBRUxzSUtDd0N1UjZPM0VVaXQ0em12dzB5cnNLRjhobGdzTH"
                        + "JpUnU4YnZWdzZuU3dzNzFta2FXN05xUmJDRVprZz1FNzM3Rjk5OA==")
                .body(payload)
                .when().post("rest/api/3/issue")
                .then().log().all().assertThat().statusCode(201)
                .contentType("application/json").extract().response().asString();

        JsonPath jsonPath = new JsonPath(createIssueResponse);
        String issueId = jsonPath.get("id");
        System.out.println("ISSUE ID " + issueId);

        //Add attachment aqui es importante porque dentro de la ruta en el when vamos a meter un contenido adicional
        //debemos meter el id del issue que lo hallamos con la consulta previa pero como esta dentro de la url es un path parameter
        //no es un query parameter porque no esta antes un ? esa es la diferencia
        String attachmentResponse = given().header("X-Atlassian-Token","no-check").pathParam("key",issueId)
                .header("Authorization","Basic ZGFuaWVsdmFsbGVqb21lcmlubzFAZ21haWwuY29tOkFUQVRUM3hGZkdGMHhNSkpwT"
                        + "XduXzNuYUtDRlBaekJPdGpkZ1B0eHRGT0dKRGltSjg4YnJlUVF3Z1ZoeUVMWGtzamUyQ2wwX2lSLVVnZDhFMmo3U3BO"
                        + "XzV4eGRMcXB3ZDdWUUFMeFhIOTR6ZzUtV25wR3VxbEVBRUxzSUtDd0N1UjZPM0VVaXQ0em12dzB5cnNLRjhobGdzTH"
                        + "JpUnU4YnZWdzZuU3dzNzFta2FXN05xUmJDRVprZz1FNzM3Rjk5OA==")
                .multiPart("file", new File("src/test/resources/files/Captura de pantalla 2025-09-08 192216.png"))
                .log().all().when().post("rest/api/3/issue/{key}/attachments")
                .then().log().all().assertThat().statusCode(200).extract().response().asString();

        JsonPath jsonPathAttachment = new JsonPath(attachmentResponse);
        //COMO DEVUELVE UNA LISTA DE OBJETOS HAY QUE COLOCAR GETLIST ES UNA LISTA
        // [
        //  { attachment 1 },
        //  { attachment 2 },
        //  { attachment 3 }
        //]para cada elemento del array raíz:
        //    saca author.displayName
        //    mételo en una lista
        List<String> displayName = jsonPathAttachment.getList("author.displayName"); //esto da una lista de displaynames de cada objeto
        System.out.println("DISPLAY NAME " + displayName.getFirst());
        Assert.assertEquals(displayName.getFirst(),"Daniel Vallejo Merino");
    }


}
