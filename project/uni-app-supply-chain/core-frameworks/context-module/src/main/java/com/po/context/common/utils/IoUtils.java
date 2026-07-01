package com.po.context.common.utils;

import java.io.Closeable;

public class IoUtils {


    public static void close(Closeable x) {
        if (x != null) {
            try {
                x.close();
            } catch (Exception ignored) {
                // ignored
            }
        }
    }


}
