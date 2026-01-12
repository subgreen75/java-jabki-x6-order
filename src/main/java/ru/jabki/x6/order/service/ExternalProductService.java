package ru.jabki.x6.order.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import ru.jabki.x6.order.model.UserExistsResponse;

import java.util.HashMap;
import java.util.Set;

@Service
public class ExternalProductService {
    private final RestClient restClient;

    public ExternalProductService() {
        this.restClient = RestClient.builder().baseUrl("http://localhost:8081/api/v1").build();
    }

    public HashMap<Long, Boolean> getProductExists(Set<Long> ids) {
        String idsString = String.join(",", ids.stream().map(String::valueOf).toList());
        return restClient
                .get()
                .uri("/product/existByIds/{ids}", idsString)
                .retrieve()
                .body(HashMap.class);
    }
}