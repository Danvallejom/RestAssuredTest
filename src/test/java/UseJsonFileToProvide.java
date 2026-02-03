
import io.restassured.RestAssured;
import org.testng.annotations.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class UseJsonFileToProvide {


    @Test
    public void executeTestUpdatePlace() throws IOException {


        RestAssured.baseURI = "https://rahulshettyacademy.com";
        //YO PUEDO HACER VALIDACIONES SIN EXTRAER EL RESPONSE UTILIZANDO EL BODY EN EL THEN Y USANDO LAS VALIDACIONES DE HAMCREST PERO SI
        //QUIERO IR MAS A FONDO LO PUEDO EXTRAER
        String response = given().log().all().queryParam("key", "qaclick123")
                .header("Content-Type", "application/json")

                // AQUI FILES READ ALL BYTES LO QUE HACE ES TRANSFORMAR EL ARCHIVO EN BYTES LUEGO HAY QUE TRANSFORMARLO DE NUEVO EN STRING
                .body(new String(Files.readAllBytes(Paths.get("src/test/resources/files/dataProvider.json"))))
                //aqui le indicamos el resource y el metodo
                .when().post("maps/api/place/add/json")
                //assert sirve para validar informacion

                //AQUI UTILIZAMOS HAMCREST PARA VALIDAR UN CAMPO EN ESPECIFICO EL METODO EQUALTO ES ESE
                //TODOS LOS METODOS COMO BODY Y HEADERS QUE ESTAN DESPUES DEL THEN SON PARA VALIDACION y en el given son para input dat
                .then().assertThat().statusCode(200).body("scope", equalTo("APP"))
                //este header se ve en los headers per de la respuesta y sirve para validar y el servicio si es autentico y no fue hackeado por ejemplo
                //para saber si si es el servicio al que estoy apuntando
                .header("server", "Apache/2.4.52 (Ubuntu)").extract().response().asString();



        System.out.println(response);


    }
}
