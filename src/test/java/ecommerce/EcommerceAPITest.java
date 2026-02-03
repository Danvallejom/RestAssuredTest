package ecommerce;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import static io.restassured.RestAssured.given;

public class EcommerceAPITest {

    @Test
    public void endToEndTest() {


        RequestSpecification requestSpecification = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
                .setContentType(ContentType.JSON).build();
        LoginRequest loginRequest = new LoginRequest();
        loginRequest.setUserEmail("danielvallejomerino1@gmail.com");
        loginRequest.setUserPassword("Test-123456");

        RequestSpecification requestLogin = given().log().all().spec(requestSpecification).body(loginRequest);
        LoginResponse loginResponse = requestLogin.when().post("/api/ecom/auth/login").then().log().all().extract().response()
                .as(LoginResponse.class);
        String token = loginResponse.getToken();
        String userId = loginResponse.getUserId();
        System.out.println("TOKEN " + token);
        System.out.println("USER ID " + userId);


        //Add Product

        RequestSpecification addProductBaseReq = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
                .addHeader("authorization", token)
                .build(); //ESTA VEZ NO VA A UTILIZAR JSON SINO FORM PARAMETERS EN EL BODY

         RequestSpecification reqAddProduct = given().log().all().spec(addProductBaseReq)
                .param("productName","Laptop")
                .param("productAddedBy",userId)
                .param("productCategory","fashion")
                .param("productSubCategory","shirts")
                .param("productPrice","11500")
                .param("productDescription","Lenovo")
                .param("productFor","men")
                .multiPart("productImage", new File("src/test/resources/files/Captura de pantalla 2025-09-08 192216.png"));

        String addProductResponse = reqAddProduct.when().post("api/ecom/product/add-product").then().log().all()
                .extract().response().asString();

        JsonPath jsonPath = new JsonPath(addProductResponse);
        String productId = jsonPath.getString("productId");

        //Create order

        RequestSpecification createOrderBaseReq = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
                .addHeader("authorization", token).setContentType(ContentType.JSON).build();


        Orders orders = new Orders();
        orders.setCountry("Colombia");
        orders.setProductOrderedId(productId);
        List<Orders> orderDetailList = new ArrayList<Orders>();
        orderDetailList.add(orders);
        CreateOrderRequest createOrderRequest = new CreateOrderRequest();
        createOrderRequest.setOrders(orderDetailList);

        RequestSpecification reqCreateOrder = given().log().all().spec(createOrderBaseReq).body(createOrderRequest);

        String responseAddOrder = reqCreateOrder.when().post("api/ecom/order/create-order").then().log().all()
                .extract().response().asString();

        System.out.println("THIS IS THE RESPONSE ORDER " + responseAddOrder);

        JsonPath orderJsonPath = new JsonPath(responseAddOrder);
        String orderId = orderJsonPath.getString("orders[0]");
        System.out.println("ORDER ID " + orderId);



        //Delete product
        RequestSpecification deleteProdBaseReq = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
                .addHeader("authorization", token).setContentType(ContentType.JSON).build();


        RequestSpecification deleteProdReq = given().log().all().spec(deleteProdBaseReq)
                .pathParam("productId",productId);
        String deleteProductResponse = deleteProdReq.when().delete("api/ecom/product/delete-product/{productId}")
                .then().log().all().extract().response().asString();

        JsonPath jsonPathDelete = new JsonPath(deleteProductResponse);
        Assert.assertEquals(jsonPathDelete.getString("message"), "Product Deleted Successfully");
        System.out.println("DELETE RESPONSE " + deleteProductResponse);


        //Delete ORDER
        RequestSpecification deleteOrderBaseReq = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
                .addHeader("authorization", token).setContentType(ContentType.JSON).build();


        RequestSpecification deleteOrderReq = given().log().all().spec(deleteOrderBaseReq)
                .pathParam("orderId",orderId);
        String deleteOrderResponse = deleteOrderReq.when().delete("api/ecom/order/delete-order/{orderId}")
                .then().log().all().extract().response().asString();

        JsonPath jsonPathDeleteOrder = new JsonPath(deleteOrderResponse);
        Assert.assertEquals(jsonPathDeleteOrder.getString("message"), "Orders Deleted Successfully");
        System.out.println("DELETE RESPONSE ORDER " + deleteOrderResponse);





        //SI LA API ESTA ESPERANDO UNA CERTIFICACION SSL VALIDA EL TEST VA A FALLAR DICIENDO QUE LA CERTIFICACION NO ES VALIDA
        //EN ESE CASO SE PUEDE HACER UN BYPASS SE HACE COMO SE MUESTRA ABAJO relaxedHTTPSValidation

        //RequestSpecification sslCertificate = given().relaxedHTTPSValidation().log().all().spec(deleteProdBaseReq)
                //.pathParam("productId",productId);



    }





}
