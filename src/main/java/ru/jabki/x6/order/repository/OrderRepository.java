package ru.jabki.x6.order.repository;

import lombok.AllArgsConstructor;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;
import ru.jabki.x6.order.exception.BadRequestException;
import ru.jabki.x6.order.model.Order;
import ru.jabki.x6.order.model.OrderLines;

@Repository
@AllArgsConstructor
public class OrderRepository {
    private static final String INSERT_ORDER = """
               INSERT INTO x6_order.orders(order_name, order_date, user_id)
               VALUES (:order_name, :order_date, :user_id)
               RETURNING *;   
            """;

    private static final String INSERT_LINES = """
               INSERT INTO x6_order.order_lines(order_id, product_id, quantity, price)
               VALUES (:order_id, :product_id, :quantity, :price)
               ;   
            """;

    private NamedParameterJdbcTemplate jdbcTemplate;
    private final OrderMapper orderMapper;

    public Order insert(final Order order) {
        Order result = jdbcTemplate.queryForObject(INSERT_ORDER, orderToSql(order), orderMapper);;
        for (OrderLines orderLine : order.getOrder_lines()) {
            jdbcTemplate.update(INSERT_LINES, orderLineToSql(orderLine, result));
        }
        return result;
    }

    private MapSqlParameterSource orderToSql(final Order order) {
        final MapSqlParameterSource params = new MapSqlParameterSource();
        params.addValue("order_id", order.getOrder_id());
        params.addValue("order_name", order.getOrder_name());
        params.addValue("order_date", order.getOrder_date());
        params.addValue("user_id", order.getUser_id());
        return params;
    }

    private MapSqlParameterSource orderLineToSql(OrderLines orderLine, Order order) {
        final MapSqlParameterSource params = new MapSqlParameterSource();
        params.addValue("order_id", order.getOrder_id());
        params.addValue("product_id", orderLine.getProduct_id());
        params.addValue("quantity", orderLine.getQuantity());
        params.addValue("price", orderLine.getPrice());
        return params;
    }
}