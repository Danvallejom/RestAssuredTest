import files.Payload;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class DynamicJson {


    @Test(dataProvider = "BooksData")
    //tengo que pasarle los elemenos que va a returnar el dataprovider ojo el orden la cantidad de argumentos y el tipo de datos
    //debe coincidir con el dataprovider sino colapsa
    public void addBook(String isbn, String aisle) {
        RestAssured.baseURI = "https://rahulshettyacademy.com";

//        String response = given().log().all().header("Content-Type", "application/json")
//                .body(Payload.AddBook("adsf","6464"))
//                .when().post("Library/Addbook.php")
//                .then().log().all().assertThat().statusCode(200).extract().response().asString();


        String response = given().log().all().header("Content-Type", "application/json")
                .body(Payload.addBook(isbn,aisle))
                .when().post("Library/Addbook.php")
                .then().log().all().assertThat().statusCode(200).extract().response().asString();

        JsonPath jsonPath = ReusableMethods.rawToJson(response);
        String id = jsonPath.get("ID");
        System.out.println("ID " +  id);
    }


    // se usa para proveer varios datos de prueba con una coleccion de arreglos
    @DataProvider(name = "BooksData")
    public Object[][] getData() {

        //array= collection of elements
        //multidimensional array = collection of arrays
        return new Object[][]{
                {"ardsa", "8596"},
                {"bbdbc", "7582"},
                {"bvmgh", "3569"}
        };

    }

}
