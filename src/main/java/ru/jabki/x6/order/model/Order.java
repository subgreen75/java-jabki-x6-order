package ru.jabki.x6.order.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
@AllArgsConstructor
@Builder
public class Order {
    private long order_id;
    private String order_name;
    private LocalDate order_date;
    private long user_id;
    private List<OrderLines> order_lines;
}