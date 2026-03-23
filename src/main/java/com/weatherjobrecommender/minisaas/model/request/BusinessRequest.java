package com.weatherjobrecommender.minisaas.model.request;

import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BusinessRequest {

    private Long id;

    @Size(min = 3, max = 64)
    private String name;

}
