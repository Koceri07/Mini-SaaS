package com.weatherjobrecommender.minisaas.model.response;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
public class ApiResponse implements Serializable {

    private String code;
    private String message;
    private Object data;

    public ApiResponse(Object data){
        this.code = "200";
        this.message = "successfully";
        this.data = data;
    }
    public ApiResponse(Object data, String code){
        this.code = code;
        this.data = data;
        message = "successfully";
    }



    public void badRequest(Object data){
        this.code = "500";
        this.message = "Bad Request";
        this.data = data;
    }

}
