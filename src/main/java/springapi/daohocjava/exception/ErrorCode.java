package springapi.daohocjava.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import springapi.daohocjava.model.enums.ResponseStatus;

@Getter
public enum ErrorCode {
    SYSTEM_ERROR(ResponseStatus.ERROR, "Hệ thống lỗi, vui lòng kiểm tra và thử lại",
            HttpStatus.BAD_REQUEST),

    UNAUTHENTICATED(ResponseStatus.ERROR, "Yêu cầu không được xác thực, vui lòng kiểm tra và thử lại",
            HttpStatus.UNAUTHORIZED),

    UNAUTHROZIRATION(ResponseStatus.ERROR, "Yêu cầu bị từ chối, bạn không được cấp quyền truy cập tài nguyên này",
            HttpStatus.FORBIDDEN),

    USER_NOT_FOUND(ResponseStatus.ERROR, "Không tìm thấy người dùng",
            HttpStatus.BAD_REQUEST),

    NOTFOUND(ResponseStatus.ERROR, "Không tìm thấy",
            HttpStatus.BAD_REQUEST),

    EXISTED(ResponseStatus.ERROR, "Đã tồn tại",
            HttpStatus.BAD_REQUEST),

    INVALID(ResponseStatus.ERROR, "Không hợp lệ",
            HttpStatus.BAD_REQUEST),

    CAMPAIGN_NOT_FOUND(ResponseStatus.ERROR, "Không tìm thấy chiến dịch",
            HttpStatus.NOT_FOUND),

    CAMPAIGN_EXISTED(ResponseStatus.ERROR, "Chiến dịch đã tồn tại",
            HttpStatus.BAD_REQUEST),

    CAMPAIGN_DELETE_NOT_ALLOW(ResponseStatus.ERROR, "Không thể xóa chiến dịch",
            HttpStatus.BAD_REQUEST),
    ;



    ErrorCode(ResponseStatus status, String message, HttpStatusCode statusCode) {
        this.code = status.getStatusId();
        this.message = message;
        this.statusCode = statusCode;
    }

    private final int code;
    private final String message;
    private final HttpStatusCode statusCode;
}
