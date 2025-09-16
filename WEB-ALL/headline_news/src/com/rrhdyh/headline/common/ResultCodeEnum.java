package com.rrhdyh.headline.common;



public enum ResultCodeEnum {
    SUCCESS(200,"SUCCESS"),
    USERNAME_ERROR(501,"USERNAME_ERROR"),
    PASSWORD_ERROR(502,"PASSWORD_ERROR"),
    NOT_LOGIN(504,"NOT_LOGIN"),
    USERNAME_USED(505,"USERNAME_USED");
    private Integer code;
    private String message;

    private ResultCodeEnum(Integer code, String message) {
        this.code = code;
        this.message = message;
    }

    public Integer getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}
