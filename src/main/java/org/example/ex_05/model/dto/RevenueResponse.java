package org.example.ex_05.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class RevenueResponse {

    private String period;

    private Double revenue;
}
