package com.po.context.auth.login.model;

import io.swagger.v3.oas.annotations.media.Schema;

import java.io.Serial;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
/*

*/
/**
 * 登录参数模型。
 * 用于封装用户登录时所需的各种参数，包括设备信息和扩展信息。
 *//*

@Schema(description = "登录参数模型")
public class LoginParamModel implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    */
/**
     * 设备信息。
     * <p>
     * 记录用户登录时使用的设备信息，如设备类型、操作系统等。
     *//*

    @Schema(description = "设备信息")
    private String device;

    */
/**
     * 扩展信息。
     * <p>
     * 用于存储额外的登录参数，可以包含任意键值对。
     *//*

    @Schema(description = "扩展信息")
    public Map<String, Object> extraData;

    public String getDevice() {
        return device;
    }

    public LoginParamModel setDevice(String device) {
        this.device = device;
        return this;
    }

    public LoginParamModel setExtra(String key, Object value) {
        if(this.extraData == null) {
            this.extraData = new LinkedHashMap<>();
        }
        this.extraData.put(key, value);
        return this;
    }

    public Object getExtra(String key) {
        if(this.extraData == null) {
            return null;
        }
        return this.extraData.get(key);
    }

    public Map<String, Object> getExtraData() {
        if(this.extraData == null) {
            this.extraData = new LinkedHashMap<>();
        }
        return extraData;
    }

}
*/
