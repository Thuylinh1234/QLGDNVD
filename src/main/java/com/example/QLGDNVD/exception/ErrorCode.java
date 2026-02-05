package com.example.QLGDNVD.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
@AllArgsConstructor
public enum ErrorCode {


    TRANSACTION_NOT_FOUND(40401, "Không tìm thấy giao dịch", HttpStatus.NOT_FOUND),
    TRANSACTION_CODE_EXISTED(40001, "Mã giao dịch vừa thêm đã tồn tại", HttpStatus.BAD_REQUEST),

    CUSTOMER_NOT_FOUND(40402, "Khách hàng không tồn tại", HttpStatus.NOT_FOUND),

    INVALID_TRANSACTION_CODE(40002, "Mãt giao dịch phải đúng định dạng MGD-XXXX", HttpStatus.BAD_REQUEST),
    INVALID_SERVICE_TYPE(40003, "Loại dịch vụ không hợp lệ", HttpStatus.BAD_REQUEST),
    INVALID_TRANSACTION_DATE(40004, "Ngày giao dịch phải lớn hơn ngày hiện tại", HttpStatus.BAD_REQUEST),
    INVALID_PRICE(40005, "Đơn giá phải lớn hơn 500.000 (VND)", HttpStatus.BAD_REQUEST),
    INVALID_AREA(40006, "Diện tích phải lớn hơn 20 (m2)", HttpStatus.BAD_REQUEST),

    NO_RESULT_FOUND(40403, "Không tìm thấy kết quả", HttpStatus.NOT_FOUND);


    int code;
    String message;
    HttpStatus status;
}
