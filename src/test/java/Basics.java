import files.Payload;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.testng.Assert;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class Basics {

    public static void main(String[] args) {

        //validate if add place api is working as expected

        //given all input details
        //when submit the api  resource, http method
        //then  validate de response

        RestAssured.baseURI = "https://rahulshettyacademy.com";
        //esto es estatico este paquete el automaticamente le pone import static
        //el body necesita el formato en string pero tenemos un json
        //lo copiamos y pegamos y el automaticamente escapa las comillas usando \ antes de cada comilla

        executeTestWithoutlogs();

        // si yo quisiera ver el log de todo lo que estoy ingresando y respondiendo
        //utilizo log().all()  pero despues de cada etapa given o then

        System.out.println("********************SEGUNDO INTENTO*******************");

//        executeTestsWithLogs();
//        executeTestsWithAssertions();
//        executeTestsWithAssertions();
//        executeTestWithExternalFile();
//        executeTestExtractEntireResponse();
        executeTestUpdatePlace();
        //Add place update plca with new address get place to validate if new addres is present in the response

    }


    private static void executeTestWithoutlogs() {
        given().queryParam("key", "qaclick123")
                .header("Content-Type", "application/json")
                .body("{\n" +
                        "\"location\": {\n" +
                        "\"lat\": -38.383494,\n" +
                        "\"lng\": 33.427362\n" +
                        "},\n" +
                        "\"accuracy\": 50,\n" +
                        "\"name\": \"Colomb house 3\",\n" +
                        "\"phone_number\": \"(+91) 983 893 3937 444\",\n" +
                        "\"address\": \"29, side layout, cohen 09\",\n" +
                        "\"types\": [\n" +
                        "\"shoe park\",\n" +
                        "\"shop\"\n" +
                        "],\n" +
                        "\"website\": \"http://google.com\",\n" +
                        "\"language\": \"French-IN\"\n" +
                        "}")
                //aqui le indicamos el resource y el metodo
                .when().post("maps/api/place/add/json")
                //assert sirve para validar informacion
                .then().assertThat().statusCode(200);
    }

    private static void executeTestsWithLogs() {
        given().log().all().queryParam("key", "qaclick123")
                .header("Content-Type", "application/json")
                .body("{\n" +
                        "\"location\": {\n" +
                        "\"lat\": -38.383494,\n" +
                        "\"lng\": 33.427362\n" +
                        "},\n" +
                        "\"accuracy\": 50,\n" +
                        "\"name\": \"Colomb house 4\",\n" +
                        "\"phone_number\": \"(+91) 983 893 3937 444\",\n" +
                        "\"address\": \"29, side layout, cohen 09\",\n" +
                        "\"types\": [\n" +
                        "\"shoe park\",\n" +
                        "\"shop\"\n" +
                        "],\n" +
                        "\"website\": \"http://google.com\",\n" +
                        "\"language\": \"French-IN\"\n" +
                        "}")
                //aqui le indicamos el resource y el metodo
                .when().post("maps/api/place/add/json")
                //assert sirve para validar informacion
                .then().log().all().assertThat().statusCode(200);
    }


    private static void executeTestsWithAssertions() {

        given().log().all().queryParam("key", "qaclick123")
                .header("Content-Type", "application/json")
                .body("{\n" +
                        "\"location\": {\n" +
                        "\"lat\": -38.383494,\n" +
                        "\"lng\": 33.427362\n" +
                        "},\n" +
                        "\"accuracy\": 50,\n" +
                        "\"name\": \"Colomb house 4\",\n" +
                        "\"phone_number\": \"(+91) 983 893 3937 444\",\n" +
                        "\"address\": \"29, side layout, cohen 09\",\n" +
                        "\"types\": [\n" +
                        "\"shoe park\",\n" +
                        "\"shop\"\n" +
                        "],\n" +
                        "\"website\": \"http://google.com\",\n" +
                        "\"language\": \"French-IN\"\n" +
                        "}")
                //aqui le indicamos el resource y el metodo
                .when().post("maps/api/place/add/json")
                //assert sirve para validar informacion

                //AQUI UTILIZAMOS HAMCREST PARA VALIDAR UN CAMPO EN ESPECIFICO EL METODO EQUALTO ES ESE
                //TODOS LOS METODOS COMO BODY Y HEADERS QUE ESTAN DESPUES DEL THEN SON PARA VALIDACION y en el given son para input dat
                .then().log().all().assertThat().statusCode(200).body("scope", equalTo("APP"))
                //este header se ve en los headers per de la respuesta y sirve para validar y el servicio si es autentico y no fue hackeado por ejemplo
                //para saber si si es el servicio al que estoy apuntando
                .header("server", "Apache/2.4.52 (Ubuntu)");
    }


    private static void executeTestWithExternalFile() {
        given().log().all().queryParam("key", "qaclick123")
                .header("Content-Type", "application/json")
                .body(Payload.addPlace())
                //aqui le indicamos el resource y el metodo
                .when().post("maps/api/place/add/json")
                //assert sirve para validar informacion

                //AQUI UTILIZAMOS HAMCREST PARA VALIDAR UN CAMPO EN ESPECIFICO EL METODO EQUALTO ES ESE
                //TODOS LOS METODOS COMO BODY Y HEADERS QUE ESTAN DESPUES DEL THEN SON PARA VALIDACION y en el given son para input dat
                .then().log().all().assertThat().statusCode(200).body("scope", equalTo("APP"))
                //este header se ve en los headers per de la respuesta y sirve para validar y el servicio si es autentico y no fue hackeado por ejemplo
                //para saber si si es el servicio al que estoy apuntando
                .header("server", "Apache/2.4.52 (Ubuntu)");
    }


    private static void executeTestExtractEntireResponse() {

        //YO PUEDO HACER VALIDACIONES SIN EXTRAER EL RESPONSE UTILIZANDO EL BODY EN EL THEN Y USANDO LAS VALIDACIONES DE HAMCREST PERO SI
        //QUIERO IR MAS A FONDO LO PUEDO EXTRAER
         String response = given().log().all().queryParam("key", "qaclick123")
                .header("Content-Type", "application/json")
                .body(Payload.addPlace())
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
        //esta clase de rest assured permite parsear el string en un json
        JsonPath jasonPath = new JsonPath(response); //for parsing Json esto es un objeto json
        String placeId = jasonPath.getString("place_id"); // aqui el path es directo no tiene padre asi que lo pongo directo si el path es mas complejo se lo paso asi location.latitud
        System.out.println("PLACE ID " + placeId);
    }



    private static void executeTestUpdatePlace() {

        //YO PUEDO HACER VALIDACIONES SIN EXTRAER EL RESPONSE UTILIZANDO EL BODY EN EL THEN Y USANDO LAS VALIDACIONES DE HAMCREST PERO SI
        //QUIERO IR MAS A FONDO LO PUEDO EXTRAER
        String response = given().log().all().queryParam("key", "qaclick123")
                .header("Content-Type", "application/json")
                .body(Payload.addPlace())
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

        String newAddress = "Summer walk TEST";
        String oldAddress = "29, side layout, cohen 09";
        //esta clase de rest assured permite parsear el string en un json
        JsonPath jasonPath = new JsonPath(response); //for parsing Json esto es un objeto json
        String placeId = jasonPath.getString("place_id"); // aqui el path es directo no tiene padre asi que lo pongo directo si el path es mas complejo se lo paso asi location.latitud
        System.out.println("PLACE ID " + placeId);
        given().log().all().queryParam("key", "qaclick123").header("Content-Type", "application/json")
                .body("{\n" +
                        "\"place_id\":\"" + placeId + "\",\n" +
                        "\"address\":\""+ newAddress + "\",\n" +
                        "\"key\":\"qaclick123\"\n" +
                        "}")
                .when().put("maps/api/place/update/json")
                .then().log().all().assertThat().statusCode(200).body("msg", equalTo("Address successfully updated")); //si deberia funcionar pero la api de ese man se daño


        System.out.println("***********GET METHOD *****************");
        String  getPlaceResponse = given().log().all().queryParam("key", "qaclick123")
                .queryParam("place_id", placeId)
                .when().get("maps/api/place/get/json")
                .then().log().all().assertThat().statusCode(200).extract().response().asString();

        System.out.println("1 \n" + getPlaceResponse);

//        JsonPath jsonPathGet = new JsonPath(getPlaceResponse);
//        System.out.println("2 \n" + jsonPathGet);
        String actualAddress = ReusableMethods.rawToJson(getPlaceResponse).getString("address");
        System.out.println("ACTUAL ADDRESS " + actualAddress);


        Assert.assertEquals(actualAddress, newAddress); //ESTO LO HACEMOS CON TESTNG AQUI EL PRIMERO ES EL ACTUAL Y LUEGO EL ESPERADO

    }


}
