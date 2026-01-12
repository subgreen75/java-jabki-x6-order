package ru.jabki.x6.order.service;

import lombok.AllArgsConstructor;
import org.springframework.cache.annotation.CachePut;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import ru.jabki.x6.order.exception.OrderException;
import ru.jabki.x6.order.model.Order;
import ru.jabki.x6.order.model.OrderLines;
import ru.jabki.x6.order.model.UserExistsResponse;
import ru.jabki.x6.order.repository.OrderRepository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@AllArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;
    private final ExternalUserService externalUserService;
    private final ExternalProductService externalProductService;

    @Transactional(rollbackFor = Exception.class)
    public Order create(Order order) {
        validate(order);
        return orderRepository.insert(order);
    }

    private void validate(Order order) {
        if (order == null) {
            throw new OrderException("Заказ не может быть пустым");
        }

        if (!StringUtils.hasText(order.getOrder_name())) {
            throw new OrderException("Наименование заказа не может быть пустым");
        }

        if (order.getOrder_date() == null) {
            throw new OrderException("Дата заказа не может быть пустой");
        }

        // проверка пользователя
        validUserId(order);

        //проверка строк заказа
        validOrderLines(order);
    }

    private void validUserId(Order order) {
        UserExistsResponse userExistsResponse = externalUserService.getUserExists(order.getUser_id());
        if (!userExistsResponse.isStatus()) {
            throw new OrderException(userExistsResponse.getMessage());
        }
    }

    private void validOrderLines(Order order) {
        Set<Long> productIds = new HashSet<>();
        for (OrderLines orderLines : order.getOrder_lines()) {
            productIds.add(orderLines.getProduct_id());
            //проверка цены
            if (orderLines.getPrice() <= 0) {
                throw new OrderException(String.format("Ошибка обработки товара с id %d. Цена не может быть не положительной", orderLines.getProduct_id()));
            }

            //проверка количества
            if (orderLines.getQuantity() <= 0) {
                throw new OrderException(String.format("Ошибка обработки товара с id %d. Количество не может быть не положительным", orderLines.getProduct_id()));
            }
        }

        //проверка product_id со справочником товаров
        HashMap<Long, Boolean> productExistsMap = externalProductService.getProductExists(productIds);
        if (productExistsMap.containsValue(false)) {
            throw new OrderException("Есть товары с неопознанным id (см ниже список со значением false) " + productExistsMap.toString());
        }
    }
}