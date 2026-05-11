package com.example.demo.item;

import lombok.Getter;

@Getter
public class Item {
    private String name;
    private Integer price;

    public Item(String name, Integer price) {
        this.name = name;
        this.price = price;
    }
}
