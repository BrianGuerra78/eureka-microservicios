package com.bguerra.springcloud.msvc.items.controllers;

import org.springframework.web.bind.annotation.RestController;

import com.bguerra.springcloud.msvc.items.models.Item;
import com.bguerra.springcloud.msvc.items.services.ItemService;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;



@RestController
public class ItemController {

    private final ItemService service;

    public ItemController(ItemService itemService) {
        this.service = itemService;
    }

    @GetMapping
    public List<Item> list(@RequestParam(name = "nombre", required = false) String name, 
        @RequestHeader(name = "token-request", required = false) String token) {
            System.out.println(name);
            System.out.println(token);
        return service.findAll();
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<?> details(@PathVariable Long id) {
        Optional<Item> itemOptional = service.findById(id);

        if(itemOptional.isPresent()) {
            return ResponseEntity.ok(itemOptional.get());
        }
        return ResponseEntity.status(404)
        .body(Collections
            .singletonMap("message", "No existe el producto en el microservicio msvc-products"));
    }
}
