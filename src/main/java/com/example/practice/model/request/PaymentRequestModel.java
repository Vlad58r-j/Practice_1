package com.example.practice.model.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;

@Getter
@Setter
@ToString
public class PaymentRequestModel {

    @JsonProperty("transaction_id")
    private String transactionId;
    private BigDecimal sum;
    @JsonProperty("need-processing")
    private boolean needProcessing;
}
