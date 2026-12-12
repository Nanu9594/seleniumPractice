package DataProvider;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/**
 * TestNG cheat-sheet part 2: @DataProvider and @Parameters.
 */
public class DataProviderDemo {

    // =====================================================
    // 1. BASIC DATA PROVIDER (Object[][] -> rows are runs, columns are arguments)
    // =====================================================
    @DataProvider(name = "loginData")
    public Object[][] loginData() {
        return new Object[][]{
                {"tomsmith", "SuperSecretPassword!", true},
                {"tomsmith", "wrongPassword", false},
                {"unknown", "whatever", false}
        };
    }

    @Test(dataProvider = "loginData")
    public void loginTest(String username, String password, boolean expectedSuccess) {
        boolean actual = username.equals("tomsmith") && password.equals("SuperSecretPassword!");
        Assert.assertEquals(actual, expectedSuccess);
    }

    // =====================================================
    // 2. PARALLEL DATA PROVIDER (rows run in parallel threads)
    // =====================================================
    @DataProvider(name = "parallelData", parallel = true)
    public Object[][] parallelData() {
        return new Object[][]{{1}, {2}, {3}, {4}};
    }

    @Test(dataProvider = "parallelData")
    public void parallelDataTest(int number) {
        System.out.println("Thread " + Thread.currentThread().getId() + " -> " + number);
    }

    // =====================================================
    // 3. DATA PROVIDER THAT KNOWS WHICH TEST CALLED IT
    // =====================================================
    @DataProvider(name = "byMethod")
    public Object[][] byMethod(Method method) {
        if (method.getName().equals("addTest")) {
            return new Object[][]{{1, 2, 3}, {5, 5, 10}};
        }
        return new Object[][]{{0, 0, 0}};
    }

    @Test(dataProvider = "byMethod")
    public void addTest(int a, int b, int expected) {
        Assert.assertEquals(a + b, expected);
    }

    // =====================================================
    // 4. ITERATOR DATA PROVIDER (lazy; good for large data / files / DB)
    // =====================================================
    @DataProvider(name = "iteratorData")
    public Iterator<Object[]> iteratorData() {
        List<Object[]> data = Arrays.asList(
                new Object[]{"alpha"},
                new Object[]{"beta"},
                new Object[]{"gamma"});
        return data.iterator();
    }

    @Test(dataProvider = "iteratorData")
    public void iteratorTest(String value) {
        Assert.assertNotNull(value);
    }

    // =====================================================
    // 5. DATA PROVIDER IN ANOTHER CLASS
    // =====================================================
    public static class ExternalData {
        @DataProvider(name = "externalData")
        public static Object[][] externalData() {
            return new Object[][]{{"admin", 1}, {"guest", 2}};
        }
    }

    @Test(dataProvider = "externalData", dataProviderClass = ExternalData.class)
    public void externalProviderTest(String role, int level) {
        Assert.assertTrue(level > 0, role + " must have a positive level");
    }

    // =====================================================
    // 6. @Parameters (values come from testng.xml)
    //    @Optional gives a default when the parameter is not in the XML
    // =====================================================
    @Parameters({"env", "baseUrl"})
    @Test
    public void parametersTest(@Optional("qa") String env,
                               @Optional("https://the-internet.herokuapp.com") String baseUrl) {
        System.out.println("Env     : " + env);
        System.out.println("Base URL: " + baseUrl);
        Assert.assertTrue(baseUrl.startsWith("http"));
    }
}
