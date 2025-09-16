package com.rrhdyh.schedule.test;

import com.rrhdyh.schedule.util.MD5Util;
import org.testng.annotations.Test;

public class testErcrypt {
    @Test
    public void test(){
        String sssss = MD5Util.encrypt("sssss");
        System.out.println(sssss);

    }
}
