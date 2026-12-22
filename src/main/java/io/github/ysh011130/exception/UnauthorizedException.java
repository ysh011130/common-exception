package io.github.ysh011130.exception;

import org.springframework.http.HttpStatus;

public class UnauthorizedException extends BaseException {

    private static final HttpStatus STATUS = HttpStatus.UNAUTHORIZED;
    private static final String DEFAULT_CODE = "UNAUTHORIZED";
    private static final String DEFAULT_MESSAGE = "Authentication required.";

    public UnauthorizedException() {
        this(DEFAULT_CODE, DEFAULT_MESSAGE);
    }

    public UnauthorizedException(String message) {
        this(DEFAULT_CODE, message);
    }

    public UnauthorizedException(String code, String message) {
        this(code, message, message);   // logContent가 없으면 message를 그대로 사용
    }

    public UnauthorizedException(String code, String message, String logContent) {
        super(STATUS, code, message, logContent);
    }
}
