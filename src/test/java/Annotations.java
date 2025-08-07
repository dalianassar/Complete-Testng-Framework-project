import org.testng.annotations.*;

public class Annotations {
    @BeforeSuite
    public void beforeSuite() {
        System.out.println("First suite");
    }

    @BeforeClass
    public void beforeClass() {
        System.out.println("second class");

    }

    @BeforeTest
    public void beforetest() {
        System.out.println("test");

    }

    @BeforeMethod
    public void beforeMet() {
        System.out.println(" before method");

    }

    @Test
    public void testCas1() {
        System.out.println("test 1");

    }

    @Test
    public void test2() {
        System.out.println("test 2 ");
    }

    @BeforeSuite
    public void afterSuite() {

    }

    @AfterClass
    public void afterClass() {
        System.out.println("after class");
    }

    @AfterTest
    public void afterTest() {
        System.out.println("after test");
    }

    @AfterMethod
    public void afterMethod() {
        System.out.println("after Method");
    }


}