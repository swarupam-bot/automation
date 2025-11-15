
package com.codesmith.tests.api;

import com.codesmith.utils.APIUtils;
import com.codesmith.utils.JSONUtils;
import io.restassured.response.Response;
import com.google.gson.JsonElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

public class StoreAPITest extends BaseAPITest {
    @Test(groups = {"api", "regression"})
    public void testGetStoreAPI() throws IOException {
        String endpoint = getEndpoint("core", "/api/v1/store");
        Response resp = APIUtils.get(endpoint, "admin");
        Assert.assertEquals(resp.getStatusCode(), 200);
        String actualPath = "actual-json/getStore_actual.json";
        JSONUtils.saveJsonToFile(actualPath, resp.asPrettyString());
        JsonElement expected = JSONUtils.readJsonFile("expected-json/getStore_expected.json");
        JsonElement actual = JSONUtils.readJsonFile(actualPath);
        // Fields to skip in comparison
        Set<String> ignoreFields = new HashSet<>();
        ignoreFields.add("id"); // skip 'id'
        ignoreFields.add("createdAt"); // example timestamp
        ignoreFields.add("updatedAt"); // example timestamp

        Assert.assertTrue(JSONUtils.compareJsonIgnoringFields(expected, actual, ignoreFields), "JSON mismatch. Actual saved to: " + actualPath);
        //Assert.assertTrue(JSONUtils.compareJson(expected, actual), "JSON mismatch. Actual saved to: " + actualPath);
    }
}
