package io.github.cauapincellicacchero.b3pricealert.infra.brapi;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class BrapiQuoteClient {

    private final RestClient brapiClient;

    public BrapiQuoteClient(@Value("${BRAPI_BASE_URL}") String url, @Value("${BRAPI_TOKEN}") String token) {
            this.brapiClient = RestClient.builder()
                .baseUrl(url)
                .defaultHeader("Authorization", "Bearer " + token)
                .build();

    }
}
