package dto;

import java.util.List;

public class ResponseDto<T> {
    private String message;
    private int code;
    private boolean success;
    private T data;

    public ResponseDto<T> notSuccess() {
        this.success = false;
        this.message = null;
        this.code = 500;
        return this;
    }

    public ResponseDto() {
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public ResponseDto(String message, int code, boolean success, T data) {
        this.message = message;
        this.code = code;
        this.success = success;
        this.data = data;
    }

    public String getMessage() {
        return message;
    }
    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }


}
