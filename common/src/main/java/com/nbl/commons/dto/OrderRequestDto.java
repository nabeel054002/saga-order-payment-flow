package com.nbl.commons.dto;

import lombok.*; // is it bad practice as it makes things bloaty

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderRequestDto {
    private Integer userId;
    private Integer productId;
    private Integer amount;
    private Integer orderId;
}
