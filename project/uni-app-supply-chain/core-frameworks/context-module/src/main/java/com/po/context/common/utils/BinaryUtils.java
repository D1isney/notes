package com.po.context.common.utils;

public class BinaryUtils {


    /**
     * 以2的次幂对齐
     * @param cap
     * @return
     */
    public static int alignment2Pow(int cap){
        int maxCap = 1 << 30;
        int n = -1 >>> Integer.numberOfLeadingZeros(cap - 1);
        return (n < 0) ? 1 : (n >= maxCap) ? maxCap : n + 1;
    }


}
