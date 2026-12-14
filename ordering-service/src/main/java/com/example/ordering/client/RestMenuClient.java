package com.example.ordering.client;

import com.example.ordering.dto.MenuItemDTO;
import com.example.ordering.exception.InvalidMenuItemException;
import com.example.ordering.exception.MenuUnavailableException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

@Component
public class RestMenuClient implements MenuClient {
    private final RestClient client;

    public RestMenuClient(RestClient.Builder builder, @Value("${menu.base-url}") String baseUrl) {
        var factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(2000);
        factory.setReadTimeout(3000);
        client = builder.baseUrl(baseUrl).requestFactory(factory).build();
    }

    @Override
    public MenuItemDTO getItem(String name) {
        try {
            MenuItemDTO item = client.get()
                    .uri("/menu/price?item={item}", name)
                    .retrieve()
                    .body(MenuItemDTO.class);
            if (item == null || !name.equals(item.name()) || item.price() == null
                    || item.price().signum() < 0) {
                throw new MenuUnavailableException(new IllegalStateException("Invalid menu response"));
            }
            return item;
        } catch (HttpClientErrorException.NotFound error) {
            throw new InvalidMenuItemException();
        } catch (RestClientException error) {
            throw new MenuUnavailableException(error);
        }
    }
}
