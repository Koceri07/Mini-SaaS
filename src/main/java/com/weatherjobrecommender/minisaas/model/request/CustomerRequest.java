package com.weatherjobrecommender.minisaas.model.request;

import com.weatherjobrecommender.minisaas.entity.BusinessEntity;
import jakarta.annotation.Nullable;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.Size;
import jdk.jfr.DataAmount;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.lang.NonNullApi;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CustomerRequest {

    private Long id;

    @Size(min = 3,max = 32)
    @Nullable
    private String fullName;

    @Nullable
    private String phone;

    private BusinessRequest businessRequest;

}
