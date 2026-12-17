package io.github.ysh011130.exception;

import org.springframework.http.HttpStatus;

public abstract class BaseException extends RuntimeException {

    private final HttpStatus status;
    private final String code;
    private final String logContent;


    protected BaseException(HttpStatus status, String code, String message, String logContent) {
        super(message);
        this.status = status;
        this.code = code;
        this.logContent = logContent;
    }

    public HttpStatus getStatus() {
        return status;
    }

    public String getCode() {
        return code;
    }

    public String getLogContent() {
        return logContent;
    }
}
