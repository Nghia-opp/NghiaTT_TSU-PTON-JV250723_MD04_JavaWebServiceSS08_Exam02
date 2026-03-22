package com.exam02;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

@RestControllerAdvice
public class GlobalExceptionHandler {
    // Lỗi chia cho 0
    @ExceptionHandler(ArithmeticException.class)
    public ResponseEntity<?> handleArithmetic(ArithmeticException ex) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Không thể chia cho 0");
    }

    // Lỗi nhập chữ thay vì số
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<?> handleTypeMismatch(MethodArgumentTypeMismatchException ex) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Dữ liệu nhập vào phải là số");
    }

    // Lỗi còn lại (500)
    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> handleGeneral(Exception ex) {
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Lỗi hệ thống, vui lòng thử lại sau");
    }
}
