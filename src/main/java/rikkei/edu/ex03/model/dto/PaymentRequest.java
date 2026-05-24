package rikkei.edu.ex03.model.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentRequest {

    @NotNull(message = "Amount không được để trống")
    @DecimalMin(value = "1.0", message = "Amount phải lớn hơn hoặc bằng 1")
    private Double amount;

    @NotBlank(message = "Currency không được để trống")
    private String currency;
}