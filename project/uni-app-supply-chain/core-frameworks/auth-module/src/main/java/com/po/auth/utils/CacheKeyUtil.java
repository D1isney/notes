package com.po.auth.utils;

import com.po.context.constant.CharacterConstants;

public class CacheKeyUtil {

    public static String buildDeviceCacheKey(Long userId, String device) {
        return userId + CharacterConstants.COLON + device;
    }

}
