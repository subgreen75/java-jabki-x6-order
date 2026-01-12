package ru.jabki.x6.order.repository;

import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;
import ru.jabki.x6.order.model.Order;

import java.sql.ResultSet;
import java.sql.SQLException;

@Component
public class OrderMapper implements RowMapper<Order> {
    @Override
    public Order mapRow(ResultSet rs, int rowNum) throws SQLException {
        return Order.builder()
                .order_id(rs.getInt("order_id"))
                .order_name(rs.getString("order_name"))
                .order_date(rs.getDate("order_date").toLocalDate())
                .user_id(rs.getLong("user_id"))
                .build();
    }
}
