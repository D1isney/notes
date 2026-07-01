package com.po.boot0302demo;

import java.util.ArrayList;
import java.util.List;

public class Demo {
    public static void main(String[] args) {
        demo01(50f); //{（X-100）/100}*10000+10000 这最后乘 14
        demo02(50f); //{（X-100）/100}*5000+{（X-100）/100}*500+5000+1000 这最后乘6
        demo03(50f); //{{（X-100）/100}*1000}*2+2000 这最后乘60

        List<Long> ids = new ArrayList<>();
        ids.add(1L);
    }


//    {（X-100）/100}*10000+10000 这最后乘 14
    public static void demo01(Float x){
        int y = (int)(x-100) / 100;
        y *= 10000;
        y += 10000;
        y*=14;
        System.out.println("（X-100）/100}*10000+10000对应值为：" + y);
    }

//    {（X-100）/100}*5000+{（X-100）/100}*500+5000+1000 这最后乘6
    public static void demo02(Float x){
        int y = (int)(x-100) / 100;
        y *= 5000;
        int z = (int)(x-100) / 100;
        z *= 500;
        y+=z;
        y += 5000;
        y += 1000;
        y*=6;
        System.out.println("{（X-100）/100}*5000+{（X-100）/100}*500+5000+1000对应值为：" + y);
    }
//  {{（X-100）/100}*1000}*2+2000 这最后乘60
    public static void demo03(Float x){
        int y = (int)(x-100) / 100;
        y*= 1000;
        y *= 2;
        y += 2000;
        y *= 60;
        System.out.println("{{（X-100）/100}*1000}*2+2000对应值为：" + y);
    }
}
