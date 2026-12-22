package io.github.ysh011130.exception;

import org.springframework.http.HttpStatus;

public class InternalServerException extends BaseException {

    private static final HttpStatus STATUS = HttpStatus.INTERNAL_SERVER_ERROR;
    private static final String DEFAULT_CODE = "INTERNAL_SERVER_ERROR";
    private static final String DEFAULT_MESSAGE = "Internal server error.";

    public InternalServerException() {
        this(DEFAULT_CODE, DEFAULT_MESSAGE);
    }

    public InternalServerException(String message) {
        this(DEFAULT_CODE, message);
    }

    public InternalServerException(String code, String message) {
        this(code, message, message);   // logContent가 없으면 message를 그대로 사용
    }

    public InternalServerException(String code, String message, String logContent) {
        super(STATUS, code, message, logContent);
    }
}
