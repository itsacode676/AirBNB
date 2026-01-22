package com.AirBnb.AirBnbClone.dto;

import com.AirBnb.AirBnbClone.entities.enums.PaymentStatus;
import lombok.Getter;
import lombok.Setter;


import java.math.BigDecimal;

@Getter
@Setter
public class PaymentDto{
    private Long id;
    private String transactionId;
    private BigDecimal price ;
    private PaymentStatus status;
}
