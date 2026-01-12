package ru.jabki.x6.order.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import ru.jabki.x6.order.exception.OrderException;
import ru.jabki.x6.order.model.UserExistsResponse;

@Service
public class ExternalUserService {
    private final RestClient restClient;

    public ExternalUserService() {
        this.restClient = RestClient.builder().baseUrl("http://localhost:8080/api/v1").build();
    }

    public UserExistsResponse getUserExists(long userId) {

        return restClient
                .get()
                .uri("/user/exists/{id}", userId)
                .retrieve()
                .body(UserExistsResponse.class);
    }
}
