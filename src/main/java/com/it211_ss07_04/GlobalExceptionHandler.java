package com.it211_ss07_04;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleResourceNotFound(ResourceNotFoundException ex) {
        // Chỉ trả ra cấu trúc JSON chuẩn theo yêu cầu, bảo mật hoàn toàn StackTrace
        ErrorResponse error = new ErrorResponse(404, "Không tìm thấy");
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }
}
