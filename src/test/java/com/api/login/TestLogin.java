package com.api.login;

import org.testng.Assert;
import org.testng.annotations.*;

public class TestLogin {
//    public static void main(String[] args) {
//        System.out.println("尚硅教育");
//    }



//    @Test(dependsOnMethods = {"testLogin"})
    @Test

    public void test1() {
        System.out.println("test1");
    }

    @Test
    public void test2() {
        System.out.println("test2");
    }

    @Test(priority = -1)
    public void test3() {
        System.out.println("test3");
    }


    //测试登录的用例
    @Test(enabled = true)
    public void testLogin() {
        System.out.println("测试登录");
        Assert.assertEquals(1+2,3,"1+2等于3");
//        Assert.assertEquals(1+2,3);
        Assert.assertTrue((1+2)==3,"1+2等于3");

    }


}
