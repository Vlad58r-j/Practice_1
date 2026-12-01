package com.example.practice.model.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class PaymentResponseModel {

    @JsonProperty("transaction_id")
    private String transactionId;
    @JsonProperty("bank-bik")
    private String bankBik;
    private String status;
    private ContactModel contact;
}
