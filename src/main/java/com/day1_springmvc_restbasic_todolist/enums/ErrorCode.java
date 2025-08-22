package com.day1_springmvc_restbasic_todolist.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
@AllArgsConstructor
public enum ErrorCode {
    // TODO
    TODO_NOT_FOUND("TODO_001", "Công việc không tồn tại", HttpStatus.NOT_FOUND),
    TODO_CONFLICT("TODO_002", "Trạng thái công việc không hợp lệ", HttpStatus.CONFLICT),
    TODO_FORBIDDEN("TODO_003", "Bạn không có quyền chỉnh sửa công việc này", HttpStatus.FORBIDDEN),

    // VALIDATION
    VALIDATION_FAILED("VALID_001", "Dữ liệu không hợp lệ", HttpStatus.BAD_REQUEST),
    FIELD_REQUIRED("VALID_002", "Thiếu dữ liệu bắt buộc", HttpStatus.BAD_REQUEST),
    INVALID_FORMAT("VALID_003", "Định dạng dữ liệu không hợp lệ", HttpStatus.BAD_REQUEST),

    // SYSTEM
    SYSTEM_ERROR("SYS_001", "Lỗi hệ thống nội bộ", HttpStatus.INTERNAL_SERVER_ERROR),
    EXTERNAL_SERVICE_ERROR("SYS_002", "Lỗi dịch vụ bên ngoài", HttpStatus.BAD_GATEWAY),
    DATABASE_ERROR("SYS_003", "Lỗi truy xuất cơ sở dữ liệu", HttpStatus.INTERNAL_SERVER_ERROR),

    // HTTP
    HTTP_NOT_FOUND("HTTP_404", "API không tồn tại", HttpStatus.NOT_FOUND),
    HTTP_METHOD_NOT_ALLOWED("HTTP_405", "Phương thức không được hỗ trợ", HttpStatus.METHOD_NOT_ALLOWED),
    HTTP_BAD_REQUEST("HTTP_400", "Yêu cầu không hợp lệ", HttpStatus.BAD_REQUEST);

    private final String code;
    private final String defaultMessage;
    private final HttpStatus httpStatus;
}
