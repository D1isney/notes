package com.po.context.common.utils;

import sun.misc.Unsafe;

import java.lang.reflect.Field;

public class IUnsafeUtil {

    private static final Unsafe UNSAFE;
    static {
        UNSAFE = getUnsafe();
    }

    public static Unsafe get() {
        return UNSAFE;
    }

    private static Unsafe getUnsafe() {
        Unsafe unsafe = null;
        try {
            Class<Unsafe> unsafeClass = Unsafe.class;
            Field theUnsafe = unsafeClass.getDeclaredField("theUnsafe");
            theUnsafe.setAccessible(true);
            unsafe = (Unsafe) theUnsafe.get(null);
        }catch (Exception e){
            e.printStackTrace();
        }
        return unsafe;
    }

}
