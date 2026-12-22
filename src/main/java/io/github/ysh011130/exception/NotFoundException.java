package io.github.ysh011130.exception;

import org.springframework.http.HttpStatus;

public class NotFoundException extends BaseException {

    private static final HttpStatus STATUS = HttpStatus.NOT_FOUND;
    private static final String DEFAULT_CODE = "NOT_FOUND";
    private static final String DEFAULT_MESSAGE = "Resource not found.";

    public NotFoundException() {
        this(DEFAULT_CODE, DEFAULT_MESSAGE);
    }

    public NotFoundException(String message) {
        this(DEFAULT_CODE, message);
    }

    public NotFoundException(String code, String message) {
        this(code, message, message);   // logContent가 없으면 message를 그대로 사용
    }

    public NotFoundException(String code, String message, String logContent) {
        super(STATUS, code, message, logContent);
    }
}
