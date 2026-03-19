package com.bguerra.springcloud.msvc.items.models;

import reactor.core.publisher.Mono;

public class Item {

    private Product product;
    private int quantity;

    public Item() {
    }

    public Item(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public Double getTotal() {
        return this.product.getPrice() * this.quantity;
    }

    public Mono<Product> collectList() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'collectList'");
    }
}
