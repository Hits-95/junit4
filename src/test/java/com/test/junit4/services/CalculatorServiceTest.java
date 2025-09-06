package com.test.junit4.services;


import jdk.jfr.Name;
import junit.framework.Assert;
import org.junit.*;

public class CalculatorServiceTest {

    @BeforeClass
    public static void inti(){
        System.out.println("Exicute this before test cases.");
    }

    @AfterClass
    public  static void afterTestCases(){
        System.out.println("Exicute after all test cases.");
    }

    @Before
    public void runBeforEveyTest(){
        System.out.println("test case run before each test case.");
    }
    @After
    public void runAfterTestCase(){
        System.out.println("run after each test case");
    }

//    @Test(timeout = 2000)
    @Test
    public  void addTwoNumbersTest() throws InterruptedException {
        System.out.println("add test");
        int result = CalculatorService.addTwoNumbers(12, 8);
        int expected = 20;
//        Thread.sleep(3000);
        Assert.assertEquals(expected, result);
    }

    @Test
    public  void sumOfAnyNumbersTest(){
        System.out.println("sum of any test");
        int result = CalculatorService.sumOfAnyNumbers(1,2,3,4,5);
        int expected = 15;

        Assert.assertEquals(expected, result);
    }
}
