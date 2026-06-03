package org.example.ex_05.service;

import org.example.ex_05.model.dto.RevenueResponse;

public interface ReportService {

    RevenueResponse getRevenue(String type);
}
