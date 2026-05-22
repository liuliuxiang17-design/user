package com.mist.central.entity;

import com.mist.central.exception.CommonCode;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.With;

@Data
@With
@AllArgsConstructor
@NoArgsConstructor
public class DataResponse<T> {
    private Integer code;
    private String msg;
    private T data;

    public static <T> DataResponse<T> ok() {
        return ok(null);
    }

    public static <T> DataResponse<T> ok(T data) {
        return build(CommonCode.SUCCESS.getCode(), CommonCode.SUCCESS.getMsg(), data);
    }

    public static <T> DataResponse<T> error( String msg) {
        return error(CommonCode.ERROR.getCode(), msg);
    }

    public static <T> DataResponse<T> error(Integer code, String msg) {
        return build(code, msg, null);
    }


    public static <T> DataResponse<T> build(Integer code, String msg, T data) {
        return new DataResponse<T>().withCode(code).withMsg(msg).withData(data);
    }
}
