package com.weatherjobrecommender.minisaas.model.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BusinessResponse implements Serializable {

    private Long id;

    private String name;
}
