import files.Payload;
import io.restassured.path.json.JsonPath;

import java.util.Map;
import java.util.Optional;

public class ComplexJsonParse {


    public static void main(String[] args) {
        JsonPath jsonPath = new JsonPath(Payload.coursePrice());

        //Print no de cursos
        int count = jsonPath.getInt("courses.size()"); //aqui podemos utilizar
        //directamente .size() como si fuera un array ese es el metodo y rest assured lo reconoce
        //

        System.out.println("NUMERO DE CURSOS " + count);

        //print purchase amount
        int totalAmount = jsonPath.getInt("dashboard.purchaseAmount");

        System.out.println("PURCHASE AMOUNT " + totalAmount);

        //PRINT TITLE OF THE FIRST COURSE

        String firstCourse = jsonPath.getString("courses[0].title");

        System.out.println("firstCourse " + firstCourse);

//PRINT TITLE OF THE LAST COURSE
        String lastCourse = jsonPath.getString("courses[2].title");

        System.out.println("lastCourse " + lastCourse);

        //PRINT all titles and respective prices


        for (int j = 0; j < count; j++) {

            String courseTitles = jsonPath.get("courses[" + j + "].title");
            System.out.println("pices " + jsonPath.get("courses[" + j + "].price"));
            System.out.println("courseTitles " + courseTitles);

        }

        //
        System.out.println("PRINT NO OF COPIES SOLD BY RPA COURSE");

        for (int j = 0; j < count; j++) {

            String courseTitles = jsonPath.get("courses[" + j + "].title");
            if (courseTitles.equalsIgnoreCase("RPA")) {
                int copies = jsonPath.get("courses[" + j + "].copies");
                System.out.println("copies  " + copies);
                break;
            }
        }

        getCopiesByTitle(jsonPath, "RPA");



    }


    private static Optional<Integer> getCopiesByTitle(JsonPath jsonPath, String title) {
        return jsonPath.getList("courses", Map.class)
                .stream()
                .filter(c -> title.equalsIgnoreCase((String) c.get("title")))
                .map(c -> (Integer) c.get("copies"))
                .findFirst();
    }
}
