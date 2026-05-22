package com.mist.central.exception;

import lombok.Getter;

@Getter
public class CommonCode {
    public static final CommonCode SUCCESS = CommonCode.of(200, "成功");
    public static final CommonCode ERROR = CommonCode.of(500, "服务异常");

    private int code;
    private String msg;

    public CommonCode(int code, String msg){
        this.code = code;
        this.msg = msg;
    }

    public static CommonCode of(int code, String msg) {
        return new CommonCode(code, msg);
    }
}
