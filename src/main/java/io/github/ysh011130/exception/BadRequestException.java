package io.github.ysh011130.exception;

import org.springframework.http.HttpStatus;

public class BadRequestException extends BaseException {

    private static final HttpStatus STATUS = HttpStatus.BAD_REQUEST;
    private static final String DEFAULT_CODE = "BAD_REQUEST";
    private static final String DEFAULT_MESSAGE = "Bad request.";

    public BadRequestException() {
        this(DEFAULT_CODE, DEFAULT_MESSAGE);
    }

    public BadRequestException(String message) {
        this(DEFAULT_CODE, message);
    }

    public BadRequestException(String code, String message) {
        this(code, message, message);   // logContent가 없으면 message를 그대로 사용
    }

    public BadRequestException(String code, String message, String logContent) {
        super(STATUS, code, message, logContent);
    }
}
