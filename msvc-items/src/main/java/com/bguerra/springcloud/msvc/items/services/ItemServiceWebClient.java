package com.bguerra.springcloud.msvc.items.services;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Random;

import org.springframework.context.annotation.Primary;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import com.bguerra.springcloud.msvc.items.models.Product;
import com.bguerra.springcloud.msvc.items.models.Item;

@Primary
@Service
public class ItemServiceWebClient implements ItemService {

    private final WebClient.Builder client;

    public ItemServiceWebClient(WebClient.Builder client) {
        this.client = client;
    }

    @Override
    public List<Item> findAll() {
       return client.build()
       .get()
       //.uri("http://msvc-products/api/products")
       .accept(MediaType.APPLICATION_JSON)
       .retrieve()
       .bodyToFlux(Product.class)
       .map(product ->
        new Item(product, new Random().nextInt(10) + 1))
       .collectList().block();
    }

    
    @Override
    public Optional<Item> findById(Long id) {
        Map<String, Long> params = new HashMap<>();
        params.put("id", id);
        try{
            return client.build()
                .get()
                .uri("/{id}", params)
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .bodyToMono(Product.class)
                .map(product ->
                 new Item(product, new Random().nextInt(10) + 1))
                .blockOptional();
        }catch(WebClientResponseException e){
            return Optional.empty();
        }
    }
}
