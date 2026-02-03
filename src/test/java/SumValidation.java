import files.Payload;
import io.restassured.path.json.JsonPath;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SumValidation {

    @Test //si le ponemos esta anotacion se puede testear
    public void sumOfCourses() {
        JsonPath jsonPath = new JsonPath(Payload.coursePrice());
        int count = jsonPath.getInt("courses.size()"); //aqui podemos utilizar

        int sum = 0;
        for (int j = 0; j < count; j++) {

            int price = jsonPath.get("courses[" + j + "].price");
            int copies = jsonPath.get("courses[" + j + "].copies");
            int amount = price * copies;
            System.out.println(amount);
            sum = sum + amount;
        }
        System.out.println(sum);
        int purchaseAmount = jsonPath.getInt("dashboard.purchaseAmount");
        Assert.assertEquals(sum, purchaseAmount);
    }
}
