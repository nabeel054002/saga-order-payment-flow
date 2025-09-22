package com.nbl.commons.dto;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PaymentRequestDto {
    private Integer productId;
    private Integer userId;
    private Integer amount;
}