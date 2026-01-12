package ru.jabki.x6.order.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@Builder
public class OrderLines {
    //private long line_id;
    private long product_id;
    private float quantity;
    private float price;
}
