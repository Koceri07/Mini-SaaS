package com.weatherjobrecommender.minisaas.model.response;

import com.weatherjobrecommender.minisaas.model.enums.Status;
import com.weatherjobrecommender.minisaas.model.request.CustomerRequest;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DebtResponse implements Serializable {

    private Long id;

    private CustomerResponse customerResponse;

    private Long amount;

    private LocalDate dueDate;

    private Status status;

    private String description;

}
