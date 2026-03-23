package com.weatherjobrecommender.minisaas.model.response;

import com.weatherjobrecommender.minisaas.entity.BusinessEntity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CustomerResponse implements Serializable {

    private Long id;

    private String fullName;

    private String phone;

    private BusinessResponse businessResponse;

}
