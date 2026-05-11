package org.zhenyi.common;

import lombok.Data;

/**
 * 通用返回结果封装
 */
@Data
public class R {

    // 响应码
    private Integer code;

    // 响应数据
    private Object data;

    // 响应消息
    private String msg;

    // 成功状态码
    public static final int SUCCESS = 200;
    // 失败状态码
    public static final int ERROR = 500;

    // ================ 成功返回 =================
    public static R ok() {
        R r = new R();
        r.setCode(SUCCESS);
        r.setMsg("操作成功");
        return r;
    }

    public static R ok(Object data) {
        R r = new R();
        r.setCode(SUCCESS);
        r.setData(data);
        r.setMsg("操作成功");
        return r;
    }

    public static R ok(String msg, Object data) {
        R r = new R();
        r.setCode(SUCCESS);
        r.setMsg(msg);
        r.setData(data);
        return r;
    }

    // ================ 失败返回 =================
    public static R error() {
        R r = new R();
        r.setCode(ERROR);
        r.setMsg("操作失败");
        return r;
    }

    public static R error(String msg) {
        R r = new R();
        r.setCode(ERROR);
        r.setMsg(msg);
        return r;
    }

    public static R error(int code, String msg) {
        R r = new R();
        r.setCode(code);
        r.setMsg(msg);
        return r;
    }
}
