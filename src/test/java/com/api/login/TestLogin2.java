package com.api.login;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class TestLogin2 {
    @Test(dataProvider  ="getData")
//    @Parameters({"username", "password"})

    public void testlog2(String username, String password) {
        System.out.println("username:" + username + ",password:" + password);
        System.out.println("测试login2");
    }

    //获取数据方法
    @DataProvider(name="getData")
    public Object[][] getData() {
        Object[][] data = new Object[][]{
                {"admin", "123456"},
                {"lisi", "123456"},
                {"王武","123456"}
        };
        return data;

    }

}
