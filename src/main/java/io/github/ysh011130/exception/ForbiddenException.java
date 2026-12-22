package io.github.ysh011130.exception;

import org.springframework.http.HttpStatus;

public class ForbiddenException extends BaseException {

    private static final HttpStatus STATUS = HttpStatus.FORBIDDEN;
    private static final String DEFAULT_CODE = "FORBIDDEN";
    private static final String DEFAULT_MESSAGE = "Access denied.";

    public ForbiddenException() {
        this(DEFAULT_CODE, DEFAULT_MESSAGE);
    }

    public ForbiddenException(String message) {
        this(DEFAULT_CODE, message);
    }

    public ForbiddenException(String code, String message) {
        this(code, message, message);   // logContent가 없으면 message를 그대로 사용
    }

    public ForbiddenException(String code, String message, String logContent) {
        super(STATUS, code, message, logContent);
    }
}
