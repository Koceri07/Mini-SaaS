package com.weatherjobrecommender.minisaas.model.request;

import com.weatherjobrecommender.minisaas.model.enums.Role;
import jakarta.annotation.Nullable;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserRequest {

    private Long id;

    @Size(min = 3, max = 64)
    @Nullable
    private String fullName;

    @Nullable
    @Size(min = 8, max = 32)
    private String password;

    private String email;

    private Role role;

    private BusinessRequest businessRequest;

}
