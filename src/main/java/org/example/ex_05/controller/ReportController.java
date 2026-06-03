package org.example.ex_05.controller;

import lombok.RequiredArgsConstructor;
import org.example.ex_05.model.dto.RevenueResponse;
import org.example.ex_05.service.ReportService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/reports")
@RequiredArgsConstructor
public class ReportController {

    private final ReportService reportService;

    @GetMapping("/revenue")
    @PreAuthorize("hasRole('ADMIN')")
    public RevenueResponse getRevenue(@RequestParam(defaultValue = "month") String type) {
        return reportService.getRevenue(type);
    }
}

