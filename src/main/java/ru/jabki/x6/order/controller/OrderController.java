package ru.jabki.x6.order.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.jabki.x6.order.model.Order;
import ru.jabki.x6.order.service.OrderService;

@RestController
@AllArgsConstructor
@RequestMapping("/api/v1/order")
@Tag(name = "Заказы")
public class OrderController {
    private final OrderService orderService;

    @PostMapping
    @Operation(summary = "Создать заказ")
    public Order create(@RequestBody Order order) {
        return orderService.create(order);
    }
}