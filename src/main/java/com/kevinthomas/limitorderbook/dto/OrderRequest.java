package com.kevinthomas.limitorderbook.dto;

import com.kevinthomas.limitorderbook.model.Order;
import com.kevinthomas.limitorderbook.model.OrderSide;
import com.kevinthomas.limitorderbook.model.OrderType;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.concurrent.atomic.AtomicLong;

@Setter
@Getter
public class OrderRequest {
    private static final AtomicLong idSeq = new AtomicLong(1);
    private OrderSide orderSide;
    private OrderType orderType;
    private long qty;
    private BigDecimal price;

    public Order toOrder(){
        return new Order(
                idSeq.getAndIncrement(),
                orderType, orderSide, qty, price,
                System.nanoTime()
        );
    }
}
