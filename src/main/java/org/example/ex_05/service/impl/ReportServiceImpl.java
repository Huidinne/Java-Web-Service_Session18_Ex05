package org.example.ex_05.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.ex_05.model.dto.RevenueResponse;
import org.example.ex_05.model.entity.Order;
import org.example.ex_05.repository.OrderRepository;
import org.example.ex_05.service.ReportService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ReportServiceImpl implements ReportService {

    private final OrderRepository orderRepository;

    @Override
    public RevenueResponse getRevenue(String type) {
        LocalDateTime start;
        LocalDateTime end;

        switch (type.toLowerCase()) {
            case "day" -> {
                start = LocalDate.now().atStartOfDay();
                end = start.plusDays(1);
            }
            case "month" -> {
                start = YearMonth.now().atDay(1).atStartOfDay();
                end = start.plusMonths(1);
            }
            case "year" -> {
                start = LocalDate.now().withDayOfYear(1).atStartOfDay();
                end = start.plusYears(1);
            }
            default -> throw new RuntimeException("Type không hợp lệ");
        }

        List<Order> orders = orderRepository.findByCreatedDateBetween(start, end);
        BigDecimal revenue = orders.stream()
                .map(Order::getTotalAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return new RevenueResponse(type, revenue.doubleValue());
    }
}
