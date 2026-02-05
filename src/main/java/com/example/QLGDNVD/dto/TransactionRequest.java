package com.example.QLGDNVD.dto;

import com.example.QLGDNVD.enums.ServiceType;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class TransactionRequest {

    @NotBlank(message = "Mã giao dịch không được để trống")
    @Pattern(regexp = "^MGD-\\d{4}$", message = "Mã giao dịch phải đúng định dạng MGD-XXXX")
    private String code;

    @NotNull(message = "Loại dịch vụ không được để trống")
    private ServiceType serviceType;

    @NotNull(message = "Ngày giao dịch không được để trống")
    private LocalDate transactionDate;

    @NotNull(message = "Đơn giá không được để trống")
    @Min(value = 500001, message = "Đơn giá phải lớn hơn 500.000")
    private Long price;


    @NotNull
    @DecimalMin(value = "20.01", message = "Diện tích phải lớn hơn 20")
    private Double area;

    @NotNull(message = "Khách hàng không được để trống")
    private Long customerId;
}

