package com.example;

import org.junit.Test;
import org.junit.Assert;

public class AppTest{
    @Test
    public void TestApp(){
        int a = 5;
        int b = 2;
        App app = new App();
        int sum  = app.add(a, b);
        Assert.assertEquals(7, sum);
    }
}
