package com.example.practice.model.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

@Getter
@Setter
@ToString
public class CheckAccountResponseModel {

    private String account;
    @JsonProperty("vip-client")
    private boolean vipClient;
    private boolean blocked;
    private String inn;
    private List<DebtModel> debt;
}
