package ru.jabki.x6.order.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UserExistsResponse {
    //статус поиска. если найдено status = true, иначе = false
    boolean status;
    String message;
}
