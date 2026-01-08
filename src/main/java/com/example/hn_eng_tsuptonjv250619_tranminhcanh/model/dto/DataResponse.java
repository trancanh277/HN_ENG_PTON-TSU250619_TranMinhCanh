package com.example.hn_eng_tsuptonjv250619_tranminhcanh.model.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class DataResponse<T> {
    private boolean success;
    private String message;
    private T data;
    private int HttpStatus;
    private String error;
}
