package com.kevinthomas.limitorderbook.controller;

import com.kevinthomas.limitorderbook.dto.OrderRequest;
import com.kevinthomas.limitorderbook.engine.OrderBook;
import com.kevinthomas.limitorderbook.model.Fill;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {
    public final OrderBook orderBook;

    public OrderController(OrderBook orderBook) {
        this.orderBook = orderBook;
    }

    @PostMapping
    public List<Fill> createOrder(@RequestBody OrderRequest orderRequest){
        var order = orderRequest.toOrder();
        return orderBook.processOrder(order);
    }
}
