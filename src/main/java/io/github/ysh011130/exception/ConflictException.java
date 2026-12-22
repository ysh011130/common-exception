package io.github.ysh011130.exception;

import org.springframework.http.HttpStatus;

public class ConflictException extends BaseException {

    private static final HttpStatus STATUS = HttpStatus.CONFLICT;
    private static final String DEFAULT_CODE = "CONFLICT";
    private static final String DEFAULT_MESSAGE = "Request conflicts with the current state.";

    public ConflictException() {
        this(DEFAULT_CODE, DEFAULT_MESSAGE);
    }

    public ConflictException(String message) {
        this(DEFAULT_CODE, message);
    }

    public ConflictException(String code, String message) {
        this(code, message, message);   // logContent가 없으면 message를 그대로 사용
    }

    public ConflictException(String code, String message, String logContent) {
        super(STATUS, code, message, logContent);
    }
}
