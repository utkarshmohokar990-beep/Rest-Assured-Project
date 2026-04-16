package api.test;

import static org.testng.Assert.assertEquals; 
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import java.io.FileNotFoundException;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import api.endpoints.UserEndPoints;
import io.restassured.response.Response;


@Listeners(api.utilities.MyListener.class)
public class Str_tests {
    UserEndPoints userEPT;
    Response response;
    
    @BeforeMethod
    public void setup() throws FileNotFoundException {
        userEPT = new UserEndPoints();
    }

    @Test
    public void createSTR() throws FileNotFoundException {
        response = userEPT.Create_STR();
    }

    
    @Test
    public void verifystatuscodeSTR() {
        Assert.assertEquals(response.getStatusCode(), 200);
    }

    @Test
    public void verifyresponsetime() {
        long restime = response.time();
        Assert.assertTrue(restime < 2000);
    }

    @Test
    public void verifyContentType() {
        assertEquals(response.getHeader("Content-Type"), "application/json; charset=utf-8");
    }

    @Test
    public void verifybody() {
        String remark = response
                .jsonPath()
                .getString("data.ProductDetails[0].Remark");

        Assert.assertEquals(remark, "tst", "Remark value mismatch!");
    }

    
    @Test
    public void validateSTRschema() {
        response.then()
                .assertThat()
                .body(matchesJsonSchemaInClasspath("Schema/STR_Schema.json"));
    }
    
    @Test
    public void paggindata() throws FileNotFoundException {
        response = userEPT.STRPagging();
    }

    @Test
    public void VerifyDepartmentlist() {
        response = userEPT.Departmentlist();
    }

    @Test
    public void VerifyUOMlist() {
        response = userEPT.UOM();
    }

    @Test
    public void verifysourcelist() {
        response = userEPT.Source_list();
    }

    @Test
    public void verifydestinationlist() {
        response = userEPT.Destination_list();
    }
    
    @Test
    public void updateSTR() throws FileNotFoundException {
        response = userEPT.update_STR("dcfc50cb-22b5-48cb-876a-7cef7eabba17");
        int qty = response.jsonPath().getInt("data.TotalQuantity");
        System.out.println("This is Qty: " + qty);
        Assert.assertEquals(qty, 1, "TotalQuantity is not matching!");
    }
    
    
    
}