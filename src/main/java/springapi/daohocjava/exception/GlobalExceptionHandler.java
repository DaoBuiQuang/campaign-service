package springapi.daohocjava.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import vn.vnpost.shared.enums.EnumMethodStatus;
import vn.vnpost.shared.models.MethodResult;

@ControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(value = Exception.class)
    ResponseEntity<Object> handlingException(Exception exception, WebRequest request) {
        log.error("Exception on Request: {}", request.getDescription(false), exception);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(MethodResult.error("Lỗi hệ thống"));
    }

    @ExceptionHandler(value = AppException.class)
    ResponseEntity<Object> handlingAppException(AppException exception, WebRequest request) {
        log.error("Exception on Request: {}", request.getDescription(false), exception);
        return ResponseEntity.status(exception.getErrorCode().getStatusCode())
                .body(MethodResult.error(exception.getMessage()));
    }

    @ExceptionHandler(value = MethodArgumentNotValidException.class)
    ResponseEntity<Object> handlingValidation(MethodArgumentNotValidException exception, WebRequest request) {
        log.error("Exception on Request: {}", request.getDescription(false), exception);
        BindingResult bindingResult = exception.getBindingResult();
        String firstError = bindingResult.getFieldErrors().stream()
                .findFirst()
                .map(FieldError::getDefaultMessage)
                .orElse("Dữ liệu truyền vào không hợp lệ");

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(MethodResult.builder()
                .status(EnumMethodStatus.ERROR.get())
                .message(firstError)
                .build());
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    ResponseEntity<Object> handleHttpMessageNotReadable(HttpMessageNotReadableException exception, WebRequest request) {
        log.error("Exception on Request: {}", request.getDescription(false), exception);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(MethodResult.builder()
                .status(EnumMethodStatus.ERROR.get())
                .message("Dữ liệu truyền vào không hợp lệ")
                .build());
    }

    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ResponseEntity<Object> handleMissingParams(MissingServletRequestParameterException exception) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(MethodResult.builder()
                .status(EnumMethodStatus.ERROR.get())
                .message("Tham số '"+ exception.getParameterName() +"' không được để trống")
                .build());
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<?> handleTypeMismatch(MethodArgumentTypeMismatchException exception) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(MethodResult.builder()
                .status(EnumMethodStatus.ERROR.get())
                .message("Tham số " + exception.getName() + " không đúng định dạng")
                .build());
    }
}
