package rikkei.edu.ex03.model.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RefundRequest {

    @NotBlank(message = "Transaction code không được để trống")
    @Pattern(regexp = "^[A-Za-z0-9]+$", message = "Transaction code chỉ được chứa chữ cái và chữ số, không được chứa ký tự đặc biệt")
    private String transactionCode;

    @NotNull(message = "Amount không được để trống")
    @DecimalMin(value = "1.0", message = "Amount phải lớn hơn hoặc bằng 1")
    private Double amount;
}