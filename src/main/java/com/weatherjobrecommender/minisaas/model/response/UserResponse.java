package com.weatherjobrecommender.minisaas.model.response;

import com.weatherjobrecommender.minisaas.entity.BusinessEntity;
import com.weatherjobrecommender.minisaas.model.enums.Role;
import jdk.jfr.DataAmount;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserResponse implements Serializable {

    private Long id;

    private String fullName;

    private String password;

    private String email;

    private Role role;

    private String accessToken;
    private String refreshToke;

    private BusinessResponse businessResponse;

    private boolean isActive;

}
